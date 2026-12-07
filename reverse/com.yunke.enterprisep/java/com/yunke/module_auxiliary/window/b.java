package com.yunke.module_auxiliary.window;
public final synthetic class b implements android.view.View$OnClickListener {
    public final synthetic int a;
    public final synthetic Object b;
    public final synthetic Object c;

    public synthetic b(Object p1, Object p2, int p3)
    {
        this.a = p3;
        this.b = p1;
        this.c = p2;
        return;
    }

    public final void onClick(android.view.View p4)
    {
        String v1_0 = this.c;
        com.yunkelib.newitem.yingyong.salesvoice.adapter.U_VoiceLiebiaoAdapter v2_2 = this.b;
        switch (this.a) {
            case 0:
                com.yunke.module_auxiliary.window.DragFloatingWindow.f(((com.yunke.module_auxiliary.window.DragFloatingWindow) v2_2), ((com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding) v1_0), p4);
                return;
            case 1:
                com.yunkelib.modulephone.adapter.CallDanXuanAdapter.a(((com.yunkelib.modulephone.adapter.CallDanXuanAdapter) v2_2), ((com.yunkelib.model.response.CallResultRes$DataBean$LabelResultListBean$LabelDataListBeanX) v1_0), p4);
                return;
            case 2:
                com.yunkelib.modulephone.adapter.CompanyListAdapter.a(((com.yunkelib.modulephone.adapter.CompanyListAdapter) v2_2), ((android.view.View) v1_0), p4);
                return;
            case 3:
                com.yunkelib.newitem.home.HomeNoticeAdapter.f(((com.yunkelib.newitem.home.HomeNoticeAdapter) v2_2), ((com.yunkelib.model.response.HomeNoticeModel) v1_0), p4);
                return;
            case 4:
                com.yunkelib.newitem.home.quality.QuailtyAdapter.a(((com.yunkelib.newitem.home.quality.QuailtyAdapter) v2_2), ((com.yunkelib.model.response.NotifyListRes$DataBean$PageListBean) v1_0), p4);
                return;
            case 5:
                com.yunkelib.newitem.mian.MainLaunchActivity.m(((com.yunkelib.newitem.mian.MainLaunchActivity) v2_2), ((com.yunkelib.model.response.HomeNoticeModel) v1_0), p4);
                return;
            case 6:
                com.yunkelib.newitem.tongxunlu.guanli.GuanLiCustomersAdapter.a(((com.yunkelib.newitem.tongxunlu.guanli.GuanLiCustomersAdapter) v2_2), ((com.yunkelib.model.bean.CustomerModel) v1_0), p4);
                return;
            case 7:
                com.yunkelib.newitem.tongxunlu.oldadapter.GroupAdapter.a(((com.yunkelib.newitem.tongxunlu.oldadapter.GroupAdapter) v2_2), ((com.yunkelib.newitem.tongxunlu.oldadapter.GroupAdapter$DisplayItem) v1_0), p4);
                return;
            case 8:
                com.yunkelib.newitem.tongxunlu.xiaoshou.dialog.JinduAdapter.a(((com.yunkelib.newitem.tongxunlu.xiaoshou.dialog.JinduAdapter) v2_2), ((com.yunkelib.model.bean.ProgressesModel$DataBean) v1_0), p4);
                return;
            case 9:
                com.yunkelib.newitem.widget.adapter.CascadingAdapter.f(((com.yunkelib.newitem.widget.adapter.CascadingAdapter) v2_2), ((com.yunkelib.model.bean.ShowFieldsModel$OptionsBean) v1_0), p4);
                return;
            case 10:
                com.yunkelib.newitem.wode.twowayout.BindTwoCallPopup.a(((com.yunkelib.newitem.wode.twowayout.BindTwoCallPopup) v2_2), ((String) v1_0), p4);
                return;
            case 11:
                com.yunkelib.newitem.yingyong.agenda.widget.FinishAgendaDialog.b(((com.yunkelib.newitem.yingyong.agenda.widget.FinishAgendaDialog) v2_2), ((android.widget.EditText) v1_0), p4);
                return;
            case 12:
                com.yunkelib.newitem.yingyong.bigdata.mykehu.MyKehuAdapter.a(((com.yunkelib.newitem.yingyong.bigdata.mykehu.MyKehuAdapter) v2_2), ((com.yunkelib.model.response.MyKehuResponse$DataBean) v1_0), p4);
                return;
            case 13:
                com.yunkelib.newitem.yingyong.clock.adapter.ClockNewAdapter.h(((com.yunkelib.newitem.yingyong.clock.adapter.ClockNewAdapter) v2_2), ((com.yunkelib.model.bean.ClockNewResponse$ListBean) v1_0), p4);
                return;
            case 14:
                com.yunkelib.newitem.yingyong.clock.adapter.ClockRecordAdapter.f(((com.yunkelib.model.bean.ClockDateDetailsModel) v2_2), ((android.content.Context) v1_0), p4);
                return;
            case 15:
                com.yunkelib.newitem.yingyong.clock.adapter.ClockTimeAdapter.a(((com.yunkelib.newitem.yingyong.clock.adapter.ClockTimeAdapter) v2_2), ((com.yunkelib.model.bean.ClockDateDetailsModel) v1_0), p4);
                return;
            case 16:
                com.yunkelib.newitem.yingyong.dianhuarenwu.JinXiangAdapter.a(((com.yunkelib.newitem.yingyong.dianhuarenwu.JinXiangAdapter) v2_2), ((com.yunkelib.model.response.DianhuaReenWuList$DataBean$PageBean) v1_0), p4);
                return;
            case 17:
                com.yunkelib.newitem.yingyong.dianhuarenwu.ZiDongListAdapter.a(((com.yunkelib.newitem.yingyong.dianhuarenwu.ZiDongListAdapter) v2_2), ((com.yunkelib.model.bean.CustomerModel) v1_0), p4);
                return;
            case 18:
                com.yunkelib.newitem.yingyong.gonghai.adapter.GongHaiAdapter.c(((com.yunkelib.newitem.yingyong.gonghai.adapter.GongHaiAdapter) v2_2), ((com.yunkelib.model.response.GongHaiKehuResponse$DataBean$PlanCustomersBean) v1_0), p4);
                return;
            case 19:
                com.yunkelib.newitem.yingyong.gonghai.adapter.GongHomeAdapter.a(((com.yunkelib.newitem.yingyong.gonghai.adapter.GongHomeAdapter) v2_2), ((com.yunkelib.model.response.GonghaiHomeResponse$DataBean) v1_0), p4);
                return;
            default:
                com.yunkelib.newitem.yingyong.salesvoice.adapter.U_VoiceLiebiaoAdapter.b(((com.yunkelib.newitem.yingyong.salesvoice.adapter.U_VoiceLiebiaoAdapter) v2_2), ((String) v1_0), p4);
                return;
        }
    }
}
