package com.mandara.dataprovider;

import com.mandara.dataprovider.IDataCallback;

interface IDataProvider {
    boolean getData();
    void setData(boolean key);
    void registerCallback(IDataCallback callback);
    void unregisterCallback(IDataCallback callback);
}