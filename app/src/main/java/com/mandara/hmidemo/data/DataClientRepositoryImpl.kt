package com.mandara.hmidemo.data

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.IBinder
import android.os.RemoteException
import android.util.Log
import com.mandara.dataprovider.IDataCallback
import com.mandara.dataprovider.IDataProvider
import com.mandara.hmidemo.domain.DataClientUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

class DataClientRepositoryImpl @Inject constructor(
    private val context: Context
): DataClientUseCase {
    private var service: IDataProvider? = null
    private var isBound: Boolean = false

    private val _data = MutableStateFlow(false)
    private val data: StateFlow<Boolean> = _data.asStateFlow()

    private val callback = object : IDataCallback.Stub() {
        override fun onDataChanged(newValue: Boolean) {
            _data.value = newValue
        }
    }

    private val connection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName?, binder: IBinder?) {
            service = IDataProvider.Stub.asInterface(binder)
            service?.registerCallback(callback)
            try {
                _data.value = service?.getData() ?: false
            } catch (e: RemoteException) {
                Log.e(javaClass.simpleName, "RemoteException in onServiceConnected: ${e.message}")
                _data.value = false
            }
        }

        override fun onServiceDisconnected(name: ComponentName?) {
            service = null
        }
    }

    override fun bindService() {
        val intent = Intent("com.mandara.dataprovider.DATA_SERVICE")
        intent.component = ComponentName(
            "com.mandara.dataprovider",
            "com.mandara.dataprovider.DataProviderService"
        )
        val result = context.bindService(intent, connection, Context.BIND_AUTO_CREATE)
        isBound = result
        if (!result) {
            Log.e(
                javaClass.simpleName,
                "bindService failed: Service not found or permission denied"
            )
        }
    }

    override fun unbindService() {
        if (isBound) {
            service?.unregisterCallback(callback)
            context.unbindService(connection)
            isBound = false
            Log.i(javaClass.simpleName, "Service unbound successfully")
        }
    }

    override fun updateData(value: Boolean) {
        try {
            service?.setData(value)
            _data.value = service?.getData() ?: false
        } catch (e: RemoteException) {
            Log.e(javaClass.simpleName, "RemoteException in updateData: ${e.message}")
        }
    }

    override fun getData(): StateFlow<Boolean> {
        return data
    }
}