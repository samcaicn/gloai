package com.yunke.aioutbound.view.main.customer.assist;
public final class FollowAddressPopup extends com.lxj.xpopup.core.CenterPopupView {
    public static final synthetic int A;
    public final el1 s;
    public final yv0 t;
    public final zv0 u;
    public Double v;
    public Double w;
    public android.location.Location x;
    public zk1 y;
    public final pe1 z;

    public FollowAddressPopup(com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity p1, el1 p2, yv0 p3, zv0 p4)
    {
        int v3_1;
        super(p1);
        super.s = p2;
        super.t = p3;
        super.u = p4;
        pe1 v1_1 = 0;
        if (p2 == 0) {
            v3_1 = 0;
        } else {
            v3_1 = p2.b;
        }
        super.v = v3_1;
        if (p2 != 0) {
            v1_1 = p2.c;
        }
        super.w = v1_1;
        super.z = new pe1(super, 1);
        return;
    }

    public int getImplLayoutId()
    {
        return ap3.popup_customer_follow_address;
    }

    public final void k()
    {
        android.view.View v2_6;
        android.widget.EditText v0_2 = ((android.widget.EditText) this.findViewById(jo3.et_address));
        el1 v1 = this.s;
        if (v1 == null) {
            v2_6 = 0;
        } else {
            v2_6 = v1.a;
        }
        if (v2_6 == null) {
            v2_6 = "";
        }
        v0_2.setText(v2_6);
        this.findViewById(jo3.ll_locate).setOnClickListener(new yk1(this, 0));
        this.findViewById(jo3.btn_cancel).setOnClickListener(new yk1(this, 1));
        this.findViewById(jo3.btn_save).setOnClickListener(new m9(27, v0_2, this));
        if (v1 == null) {
            this.q();
        }
        return;
    }

    public final void l()
    {
        this.t();
        return;
    }

    public final void q()
    {
        if (this.y == null) {
            Object v0_37 = ((Iterable) kotlin.collections.CollectionsKt.listOf(new String[] {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"})));
            if ((!(v0_37 instanceof java.util.Collection)) || (!((java.util.Collection) v0_37).isEmpty())) {
                Object v0_13 = v0_37.iterator();
                while (v0_13.hasNext()) {
                    if (af2.m(this.getContext(), ((String) v0_13.next())) == 0) {
                        com.yunke.lib_common.util.ToastUtils v3_1;
                        Object v0_25 = this.getContext().getSystemService("location");
                        Object v2_2 = 0;
                        if (!(v0_25 instanceof android.location.LocationManager)) {
                            v3_1 = 0;
                        } else {
                            v3_1 = ((android.location.LocationManager) v0_25);
                        }
                        long v1_13 = new java.util.ArrayList();
                        kotlin.Result$Companion v4_4 = ((Iterable) kotlin.collections.CollectionsKt.listOf(new String[] {"network", "gps"}))).iterator();
                        while (v4_4.hasNext()) {
                            long v5_2 = v4_4.next();
                            if (v3_1 != null) {
                                try {
                                    Object v0_18 = kotlin.Result.constructor-impl(Boolean.valueOf(v3_1.isProviderEnabled(((String) v5_2))));
                                } catch (Object v0_19) {
                                    v0_18 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_19));
                                }
                                if (kotlin.Result.isFailure-impl(v0_18)) {
                                    v0_18 = Boolean.FALSE;
                                }
                                if (((Boolean) v0_18).booleanValue()) {
                                    v1_13.add(v5_2);
                                }
                            }
                        }
                        if ((v3_1 != null) && (!v1_13.isEmpty())) {
                            this.s(1);
                            kotlin.Result$Companion v4_6 = new java.util.ArrayList();
                            long v5_3 = v1_13.size();
                            int v6_0 = 0;
                            Object v0_12 = 0;
                            while (v0_12 < v5_3) {
                                long v8_2 = (v0_12 + 1);
                                try {
                                    Object v0_8 = kotlin.Result.constructor-impl(v3_1.getLastKnownLocation(((String) v1_13.get(v0_12))));
                                } catch (Object v0_9) {
                                    v0_8 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_9));
                                }
                                if (kotlin.Result.isFailure-impl(v0_8)) {
                                    v0_8 = 0;
                                }
                                Object v0_11 = ((android.location.Location) v0_8);
                                if (v0_11 != null) {
                                    v4_6.add(v0_11);
                                }
                                v0_12 = v8_2;
                            }
                            Object v0_35 = v4_6.iterator();
                            if (v0_35.hasNext()) {
                                v2_2 = v0_35.next();
                                if (v0_35.hasNext()) {
                                    kotlin.Result$Companion v4_11 = ((android.location.Location) v2_2).getTime();
                                    do {
                                        int v7_7 = v0_35.next();
                                        long v8_6 = ((android.location.Location) v7_7).getTime();
                                        if (v4_11 < v8_6) {
                                            v2_2 = v7_7;
                                            v4_11 = v8_6;
                                        }
                                    } while(v0_35.hasNext());
                                }
                            }
                            Object v2_3 = ((android.location.Location) v2_2);
                            if ((v2_3 == null) || ((System.currentTimeMillis() - v2_3.getTime()) >= 120000)) {
                                this.x = v2_3;
                                long v8_1 = new zk1(this);
                                this.y = v8_1;
                                Object v2_0 = v1_13.size();
                                while (v6_0 < v2_0) {
                                    int v10_0 = (v6_0 + 1);
                                    try {
                                        v3_1.requestLocationUpdates(((String) v1_13.get(v6_0)), 0, 0, v8_1, android.os.Looper.getMainLooper());
                                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                    } catch (Object v0_5) {
                                        kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_5));
                                    }
                                    v6_0 = v10_0;
                                }
                                this.postDelayed(this.z, 8000);
                                return;
                            } else {
                                this.r(v2_3);
                                return;
                            }
                        } else {
                            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), "请先打开手机的定位服务", 0, 4, 0);
                            return;
                        }
                    }
                }
            }
            this.t.invoke();
            return;
        } else {
            return;
        }
    }

    public final void r(android.location.Location p7)
    {
        this.t();
        if (p7 == 0) {
            p7 = this.x;
        }
        if (p7 != 0) {
            this.v = Double.valueOf(p7.getLatitude());
            this.w = Double.valueOf(p7.getLongitude());
            new Thread(new fb0(8, this, p7)).start();
            return;
        } else {
            this.s(0);
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), "定位失败，请手动填写地址", 0, 4, 0);
            return;
        }
    }

    public final void s(boolean p3)
    {
        int v0_1 = this.findViewById(jo3.pb_locate);
        if (v0_1 != 0) {
            int v1;
            if (p3 == null) {
                v1 = 8;
            } else {
                v1 = 0;
            }
            v0_1.setVisibility(v1);
        }
        android.widget.TextView v2_2 = ((android.widget.TextView) this.findViewById(jo3.tv_locate));
        if (v2_2 != null) {
            String v3_1;
            if (p3 == null) {
                v3_1 = "定位当前位置";
            } else {
                v3_1 = "正在定位…";
            }
            v2_2.setText(v3_1);
        }
        return;
    }

    public final void t()
    {
        this.removeCallbacks(this.z);
        kotlin.Result$Companion v0_1 = this.y;
        if (v0_1 != null) {
            Object v3_2;
            kotlin.Unit v1 = 0;
            this.y = 0;
            Object v3_1 = this.getContext().getSystemService("location");
            if (!(v3_1 instanceof android.location.LocationManager)) {
                v3_2 = 0;
            } else {
                v3_2 = ((android.location.LocationManager) v3_1);
            }
            try {
                if (v3_2 != null) {
                    v3_2.removeUpdates(v0_1);
                    v1 = kotlin.Unit.INSTANCE;
                }
            } catch (Object v3_3) {
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_3));
                return;
            }
            kotlin.Result.constructor-impl(v1);
            return;
        } else {
            return;
        }
    }
}
