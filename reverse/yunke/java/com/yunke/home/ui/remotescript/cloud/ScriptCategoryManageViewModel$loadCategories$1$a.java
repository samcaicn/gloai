package com.yunke.home.ui.remotescript.cloud;
public final class ScriptCategoryManageViewModel$loadCategories$1$a implements java.util.Comparator {

    public ScriptCategoryManageViewModel$loadCategories$1$a()
    {
        return;
    }

    public final int compare(Object p1, Object p2)
    {
        return b4.a.a(Integer.valueOf(((com.yunke.home.model.response.ScriptCategory) p1).getSort()), Integer.valueOf(((com.yunke.home.model.response.ScriptCategory) p2).getSort()));
    }
}
