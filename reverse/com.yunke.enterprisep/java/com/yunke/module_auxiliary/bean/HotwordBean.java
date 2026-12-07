package com.yunke.module_auxiliary.bean;
public class HotwordBean {
    String lang;
    public String text;
    public int weight;

    public HotwordBean(String p1, int p2)
    {
        this.text = p1;
        this.weight = p2;
        return;
    }
}
