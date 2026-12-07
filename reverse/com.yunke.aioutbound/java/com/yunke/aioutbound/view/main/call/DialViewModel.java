package com.yunke.aioutbound.view.main.call;
public final class DialViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final java.util.ArrayList c;
    public final java.util.List d;

    public DialViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new java.util.ArrayList();
        this.d = java.util.Collections.synchronizedList(new java.util.ArrayList());
        return;
    }

    public static String d(String p2)
    {
        if (p2 == null) {
            p2 = "";
        }
        String v2_1 = kotlin.text.StringsKt.i0(p2, " ");
        String v0_2 = com.yunke.lib_common.util.PhoneUtil.INSTANCE.mainNumber(v2_1);
        if (v0_2.length() != 0) {
            return v0_2;
        } else {
            return v2_1;
        }
    }

    public final Object b(kotlin.coroutines.jvm.internal.ContinuationImpl p12)
    {
        com.yunke.aioutbound.view.main.call.a v0_2;
        if (!(p12 instanceof com.yunke.aioutbound.view.main.call.a)) {
            v0_2 = new com.yunke.aioutbound.view.main.call.a(this, p12);
        } else {
            v0_2 = ((com.yunke.aioutbound.view.main.call.a) p12);
            Object v1_2 = ((com.yunke.aioutbound.view.main.call.a) p12).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.call.a) p12).label = (v1_2 - -2147483648);
            }
        }
        java.util.List v2_1;
        Object v12_2 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.List v2_0 = v0_2.label;
        if (v2_0 == null) {
            Object v12_5;
            kotlin.ResultKt.throwOnFailure(v12_2);
            if (!nm0.g()) {
                v12_5 = 50;
            } else {
                v12_5 = 500;
            }
            v2_1 = v12_5;
            Object v12_6 = this.getContext();
            v12_6.getClass();
            int v7_0 = this.getPageNum();
            v0_2.I$0 = v2_1;
            v0_2.label = 1;
            v12_2 = nm0.a.b(v12_6, v7_0, v0_2);
            if (v12_2 != v1_1) {
                Object v12_7 = ((java.util.List) v12_2);
                if (v12_7 != null) {
                    int v7_2 = ((java.util.Collection) v12_7);
                    if ((v7_2.isEmpty() ^ String v6_1) == 1) {
                        int v3_6;
                        this.c.addAll(v7_2);
                        int v3_3 = this.getTAG();
                        v3_3.getClass();
                        int v7_3 = v12_7.size();
                        int v8_3 = this.getPageNum();
                        int v9_1 = new StringBuilder("getCallLogData: size=");
                        v9_1.append(v7_3);
                        v9_1.append("  pageNum: ");
                        v9_1.append(v8_3);
                        com.yunke.lib_common.util.LogUtil.i(v3_3, v9_1.toString());
                        int v8_4 = 0;
                        if ((com.yunke.lib_common.bean.PhoneBrandEnum.HUAWEI != com.yunke.lib_common.util.AppUtil.getPhoneType()) && (com.yunke.lib_common.bean.PhoneBrandEnum.HONOR != com.yunke.lib_common.util.AppUtil.getPhoneType())) {
                            v3_6 = 0;
                        } else {
                            v3_6 = 1;
                        }
                        int v7_9;
                        if (v12_7.size() >= v2_1) {
                            v7_9 = 0;
                        } else {
                            v7_9 = 1;
                        }
                        if (this.getPageNum() >= 20) {
                            v8_4 = 1;
                        }
                        if ((v3_6 == 0) && ((v7_9 == 0) && (v8_4 == 0))) {
                            this.setPageNum((this.getPageNum() + 1));
                            v0_2.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v12_7);
                            v0_2.I$0 = v2_1;
                            v0_2.I$1 = v3_6;
                            v0_2.I$2 = v7_9;
                            v0_2.I$3 = v8_4;
                            v0_2.label = 3;
                            if (this.b(v0_2) != v1_1) {
                                return kotlin.Unit.INSTANCE;
                            } else {
                                return v1_1;
                            }
                        } else {
                            if (v8_4 != 0) {
                                String v4_0 = this.getTAG();
                                v4_0.getClass();
                                com.yunke.lib_common.util.LogUtil.w(v4_0, "getCallLogData: 达到最大页数(20)兜底停止翻页");
                            }
                            v0_2.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v12_7);
                            v0_2.I$0 = v2_1;
                            v0_2.I$1 = v3_6;
                            v0_2.I$2 = v7_9;
                            v0_2.I$3 = v8_4;
                            v0_2.label = 2;
                            if (this.c(v0_2) != v1_1) {
                                return kotlin.Unit.INSTANCE;
                            }
                        }
                    }
                }
                v0_2.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v12_7);
                v0_2.I$0 = v2_1;
                v0_2.label = 4;
                if (this.c(v0_2) == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = v0_2.I$0;
                kotlin.ResultKt.throwOnFailure(v12_2);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v12_2);
                    return kotlin.Unit.INSTANCE;
                } else {
                    if (v2_0 == 3) {
                        kotlin.ResultKt.throwOnFailure(v12_2);
                        return kotlin.Unit.INSTANCE;
                    } else {
                        if (v2_0 != 4) {
                            br2.j("call to \'resume\' before \'invoke\' with coroutine");
                            return 0;
                        } else {
                            kotlin.ResultKt.throwOnFailure(v12_2);
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object c(kotlin.coroutines.jvm.internal.ContinuationImpl p18)
    {
        Boolean v2_1;
        if (!(p18 instanceof com.yunke.aioutbound.view.main.call.b)) {
            v2_1 = new com.yunke.aioutbound.view.main.call.b(this, p18);
        } else {
            v2_1 = ((com.yunke.aioutbound.view.main.call.b) p18);
            java.util.ArrayList v3_10 = ((com.yunke.aioutbound.view.main.call.b) p18).label;
            if ((v3_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.call.b) p18).label = (v3_10 - -2147483648);
            }
        }
        Boolean v2_3;
        androidx.lifecycle.MutableLiveData v1_1 = v2_1.result;
        java.util.ArrayList v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.LinkedHashMap v4_0 = v2_1.label;
        int v5_0 = 0;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v1_1);
            java.util.LinkedHashMap v4_5 = this.c;
            String v8_5 = new java.util.ArrayList();
            String v9_5 = v4_5.size();
            String v10_0 = 0;
            while (v10_0 < v9_5) {
                String v11_6 = v4_5.get(v10_0);
                v10_0++;
                String v11_8 = ((com.yunke.module_api.bean.CallLogBean) v11_6).get_id();
                if (v11_8 != null) {
                    v8_5.add(v11_8);
                }
            }
            androidx.lifecycle.MutableLiveData v1_14 = com.yunke.module_db.manage.CallRecordDbManage.INSTANCE.queryByPhoneCallIds(v8_5);
            java.util.LinkedHashMap v4_14 = this.c;
            String v8_11 = v4_14.size();
            String v9_8 = 0;
            while (v9_8 < v8_11) {
                String v10_10 = v4_14.get(v9_8);
                v9_8++;
                String v10_11 = ((com.yunke.module_api.bean.CallLogBean) v10_10);
                v10_11.setNumber(com.yunke.aioutbound.view.main.call.DialViewModel.d(v10_11.getNumber()));
                String v11_15 = v10_11.get_id();
                if (v11_15 == null) {
                    v11_15 = "";
                }
                String v11_17 = ((com.yunke.module_db.bean.CallRecordDbBean) v1_14.get(v11_15));
                if (v11_17 != null) {
                    v10_11.setAICall(1);
                    if (v11_17.getIntention().length() > 0) {
                        v10_11.setIntention(v11_17.getIntention());
                    }
                    String v11_18 = v11_17.getRemark();
                    StringBuilder v12_0 = "";
                    if ((v11_18 != null) && (v11_18.length() != 0)) {
                        int v14_2 = kotlin.text.StringsKt.z("\"bridgeType\":3", 0, 6, v11_18);
                        int vtmp51 = kotlin.text.StringsKt.z("\"bridgeType\":4", 0, 6, v11_18);
                        if (v14_2 < 0) {
                            if (vtmp51 >= 0) {
                                String v6_2 = v10_11.getGeocodedLocation();
                                if (v6_2 != null) {
                                    v12_0 = v6_2;
                                } else {
                                }
                                String v6_4;
                                if (v12_0.length() <= 0) {
                                    v6_4 = "AxB";
                                } else {
                                    String v6_5 = v10_11.getGeocodedLocation();
                                    String v11_1 = new StringBuilder("AxB ");
                                    v11_1.append(v6_5);
                                    v6_4 = v11_1.toString();
                                }
                                v10_11.setGeocodedLocation(v6_4);
                            }
                        } else {
                            String v6_6 = this.getContext();
                            v6_6.getClass();
                            String v6_7 = v6_6.getString(com.yunke.lib_common.R$string.bridge_type_two_way);
                            v6_7.getClass();
                            String v11_3 = v10_11.getGeocodedLocation();
                            if (v11_3 != null) {
                                v12_0 = v11_3;
                            } else {
                            }
                            if (v12_0.length() > 0) {
                                String v11_5 = v10_11.getGeocodedLocation();
                                StringBuilder v12_2 = new StringBuilder();
                                v12_2.append(v6_7);
                                v12_2.append(" ");
                                v12_2.append(v11_5);
                                v6_7 = v12_2.toString();
                            }
                            v10_11.setGeocodedLocation(v6_7);
                        }
                    }
                }
            }
            Boolean v2_7;
            java.util.LinkedHashMap v4_15 = this.c;
            v2_1.L$0 = v1_14;
            v2_1.label = 1;
            if (v4_15 == null) {
                v2_7 = 0;
            } else {
                v2_7 = new java.util.LinkedHashMap();
                String v6_24 = v4_15.size();
                String v8_12 = 0;
                while (v8_12 < v6_24) {
                    String v9_9 = v4_15.get(v8_12);
                    v8_12++;
                    String v10_9 = com.yunke.aioutbound.view.main.call.DialViewModel.d(((com.yunke.module_api.bean.CallLogBean) v9_9).getNumber());
                    String v11_10 = v2_7.get(v10_9);
                    if (v11_10 == null) {
                        v11_10 = new java.util.ArrayList();
                        v2_7.put(v10_9, v11_10);
                    }
                    ((java.util.List) v11_10).add(v9_9);
                }
            }
            if (v2_7 != v3_1) {
                v2_3 = v1_14;
                v1_1 = v2_7;
            } else {
                return v3_1;
            }
        } else {
            if (v4_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                v2_3 = ((java.util.Map) v2_1.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
            }
        }
        androidx.lifecycle.MutableLiveData v1_2 = ((java.util.Map) v1_1);
        if (v1_2 != null) {
            this.d.getClass();
            androidx.lifecycle.MutableLiveData v1_4 = v1_2.entrySet().iterator();
            while (v1_4.hasNext()) {
                java.util.LinkedHashMap v4_7 = ((java.util.Map$Entry) v1_4.next());
                if (!((java.util.Collection) v4_7.getValue()).isEmpty()) {
                    String v6_23 = ((com.yunke.module_api.bean.CallLogBean) ((java.util.List) v4_7.getValue()).get(0));
                    v6_23.setCount(((java.util.List) v4_7.getValue()).size());
                    v6_23.setNumber(com.yunke.aioutbound.view.main.call.DialViewModel.d(v6_23.getNumber()));
                    this.d.add(v6_23);
                }
            }
            androidx.lifecycle.MutableLiveData v1_6 = com.yunke.module_db.manage.CustomerDbManage.INSTANCE.query();
            if (v1_6 == null) {
                v1_6 = kotlin.collections.CollectionsKt.emptyList();
            }
            androidx.lifecycle.MutableLiveData v1_7 = ((Iterable) v1_6);
            java.util.LinkedHashMap v4_4 = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(kotlin.collections.CollectionsKt.i(v1_7)), 16));
            androidx.lifecycle.MutableLiveData v1_8 = v1_7.iterator();
            while (v1_8.hasNext()) {
                java.util.ArrayList v3_9 = v1_8.next();
                v4_4.put(((com.yunke.module_db.bean.CustomerDbBean) v3_9).getCellPhone(), v3_9);
            }
            this.d.getClass();
            try {
                java.util.ArrayList v3_8 = new java.util.ArrayList(((java.util.Collection) this.d));
                androidx.lifecycle.MutableLiveData v1_10 = v3_8.size();
            } catch (kotlin.Unit v0_2) {
                throw v0_2;
            }
            while (v5_0 < v1_10) {
                String v6_12 = v3_8.get(v5_0);
                v5_0++;
                String v6_13 = ((com.yunke.module_api.bean.CallLogBean) v6_12);
                String v8_0 = v6_13.get_id();
                if (v8_0 == null) {
                    v8_0 = "";
                }
                if (v2_3.get(v8_0) == null) {
                    String v9_0 = v6_13.getNumber();
                    if (v9_0 == null) {
                        v9_0 = "";
                    }
                    String v8_3 = com.yunke.module_db.manage.CallRecordDbManage.INSTANCE.queryIntention(v9_0);
                    if (v8_3 != null) {
                        String v9_1 = this.getTAG();
                        v9_1.getClass();
                        String v10_1 = v6_13.get_id();
                        String v11_9 = v8_3.getPhoneCallId();
                        StringBuilder v12_4 = new StringBuilder();
                        v12_4.append(v10_1);
                        v12_4.append("            ");
                        v12_4.append(v11_9);
                        v12_4.append("       如果对不上，那就是人工接听");
                        com.yunke.lib_common.util.LogUtil.i(v9_1, v12_4.toString());
                        v6_13.setAICall(kotlin.jvm.internal.Intrinsics.areEqual(v6_13.get_id(), v8_3.getPhoneCallId()));
                        if (v6_13.isAICall()) {
                            v6_13.setIntention(v8_3.getIntention());
                        }
                    }
                }
                String v8_8;
                String v8_7 = v6_13.getNumber();
                if (v8_7 == null) {
                    v8_8 = 0;
                } else {
                    v8_8 = ((com.yunke.module_db.bean.CustomerDbBean) v4_4.get(v8_7));
                }
                if (v8_8 != null) {
                    v6_13.setName(v8_8.getCustomerName());
                    v6_13.setCompany(v8_8.getCompany());
                    v6_13.setTitle(v8_8.getPosition());
                }
            }
            this.getRefreshLiveData().postValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
            this.a.postValue(this.d);
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    public final void e(android.content.Context p7, String p8, String p9)
    {
        p7.getClass();
        p8.getClass();
        p9.getClass();
        if (!kotlin.text.StringsKt.isBlank(p8)) {
            q40.x(p7, p8, p9, 0, new qh(this, 10), 24);
            return;
        } else {
            this.getToastLd().postValue("号码为空，无法拨号");
            return;
        }
    }

    public final void loadData(android.content.Context p7)
    {
        p7.getClass();
        super.loadData(p7);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new b51(this, 0), 2, 0);
        return;
    }
}
