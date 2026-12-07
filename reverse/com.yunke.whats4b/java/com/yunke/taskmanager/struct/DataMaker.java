package com.yunke.taskmanager.struct;
public class DataMaker {
    private java.util.HashMap map;

    public DataMaker()
    {
        this.map = new java.util.HashMap();
        return;
    }

    public java.util.HashMap get()
    {
        return this.map;
    }

    public com.yunke.taskmanager.struct.DataMaker put(String p2, Object p3)
    {
        this.map.put(p2, p3);
        return this;
    }
}
