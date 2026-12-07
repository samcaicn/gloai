package com.yunke.helper.ui.task.adapter;
public class TaskMoreDetailsAdapter extends com.chad.library.adapter.base.BaseProviderMultiAdapter {
    public static final int TASK_MODER_DETAILS_FILE = 5;
    public static final int TASK_MODER_DETAILS_GROUP_TITLE = 0;
    public static final int TASK_MODER_DETAILS_IMG = 2;
    public static final int TASK_MODER_DETAILS_LINK = 4;
    public static final int TASK_MODER_DETAILS_TEXT = 1;
    public static final int TASK_MODER_DETAILS_VIDEO = 3;

    public TaskMoreDetailsAdapter()
    {
        this.addItemProvider(new com.yunke.helper.ui.task.adapter.provider.TaskMoreDetailsTitleProvider());
        this.addItemProvider(new com.yunke.helper.ui.task.adapter.provider.TaskMoreDetailsTextProvider());
        this.addItemProvider(new com.yunke.helper.ui.task.adapter.provider.TaskMoreDetailsImgProvider());
        this.addItemProvider(new com.yunke.helper.ui.task.adapter.provider.TaskMoreDetailsVideoProvider());
        this.addItemProvider(new com.yunke.helper.ui.task.adapter.provider.TaskMoreDetailsLinkProvider());
        this.addItemProvider(new com.yunke.helper.ui.task.adapter.provider.TaskMoreDetailsFileProvider());
        return;
    }

    protected int getItemType(java.util.List p1, int p2)
    {
        return ((com.yunke.helper.entity.TaskMoreDetailsMultiEntity) p1.get(p2)).getType();
    }
}
