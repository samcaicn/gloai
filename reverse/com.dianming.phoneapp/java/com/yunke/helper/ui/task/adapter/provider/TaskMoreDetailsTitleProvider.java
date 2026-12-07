package com.yunke.helper.ui.task.adapter.provider;
public class TaskMoreDetailsTitleProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {

    public TaskMoreDetailsTitleProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, com.yunke.helper.entity.TaskMoreDetailsMultiEntity p7)
    {
        if (p7 != null) {
            ((android.widget.TextView) p6.findView(2131366050)).setText(p7.getTitle());
            if (p7.getTitle() != null) {
                int v1_1 = p7.getTitle();
                v1_1.getClass();
                int v3_0 = -1;
                switch (v1_1.hashCode()) {
                    case 719625:
                        if (v1_1.equals("图片")) {
                            v3_0 = 0;
                        } else {
                        }
                        break;
                    case 825935:
                        if (v1_1.equals("文件")) {
                            v3_0 = 1;
                        } else {
                        }
                        break;
                    case 832133:
                        if (v1_1.equals("文本")) {
                            v3_0 = 2;
                        } else {
                        }
                        break;
                    case 1132427:
                        if (v1_1.equals("视频")) {
                            v3_0 = 3;
                        } else {
                        }
                        break;
                    case 1207911:
                        if (v1_1.equals("链接")) {
                            v3_0 = 4;
                        } else {
                        }
                        break;
                    default:
                }
                switch (v3_0) {
                    case 0:
                        p6.setImageResource(2131363594, 2131232492);
                        break;
                    case 1:
                        p6.setImageResource(2131363594, 2131232491);
                        break;
                    case 2:
                        p6.setImageResource(2131363594, 2131232494);
                        break;
                    case 3:
                        p6.setImageResource(2131363594, 2131232495);
                        break;
                    case 4:
                        p6.setImageResource(2131363594, 2131232493);
                        break;
                    default:
                }
            }
            android.widget.TextView v6_2 = ((android.widget.TextView) p6.findView(2131365664));
            if (!p7.isOpen()) {
                String v7_3 = androidx.core.content.ContextCompat.getDrawable(this.getContext(), 2131232092);
                if (v7_3 != null) {
                    v7_3.setBounds(0, 0, v7_3.getMinimumWidth(), v7_3.getMinimumHeight());
                }
                v6_2.setCompoundDrawables(0, 0, v7_3, 0);
                v6_2.setText("展开");
            } else {
                String v7_6 = androidx.core.content.ContextCompat.getDrawable(this.getContext(), 2131232096);
                if (v7_6 != null) {
                    v7_6.setBounds(0, 0, v7_6.getMinimumWidth(), v7_6.getMinimumHeight());
                }
                v6_2.setCompoundDrawables(0, 0, v7_6, 0);
                v6_2.setText("收起");
                return;
            }
        }
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.helper.entity.TaskMoreDetailsMultiEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 0;
    }

    public int getLayoutId()
    {
        return 2131559719;
    }
}
