package com.yunke.home.ui.main.room;
public final class RoomViewModel extends androidx.lifecycle.ViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final com.yunke.home.model.request.RoomInfo b;
    public final kotlin.c c;

    public RoomViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new com.yunke.home.model.request.RoomInfo("", "", "", 0, 0);
        this.c = kotlin.d.a(com.yunke.home.ui.main.room.RoomViewModel$studioRepository$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.home.model.request.RoomInfo a(com.yunke.home.ui.main.room.RoomViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.home.data.StudioRepository b(com.yunke.home.ui.main.room.RoomViewModel p0)
    {
        return p0.g();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.main.room.RoomViewModel p0)
    {
        return p0.a;
    }

    private final com.yunke.home.data.StudioRepository g()
    {
        return ((com.yunke.home.data.StudioRepository) this.c.getValue());
    }

    public final Object d(com.yunke.home.model.request.RoomInfo p5, kotlin.coroutines.c p6)
    {
        com.yunke.home.ui.main.room.RoomViewModel$deleteRoom$1 v0_2;
        if (!(p6 instanceof com.yunke.home.ui.main.room.RoomViewModel$deleteRoom$1)) {
            v0_2 = new com.yunke.home.ui.main.room.RoomViewModel$deleteRoom$1(this, p6);
        } else {
            v0_2 = ((com.yunke.home.ui.main.room.RoomViewModel$deleteRoom$1) p6);
            Object v1_2 = ((com.yunke.home.ui.main.room.RoomViewModel$deleteRoom$1) p6).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.main.room.RoomViewModel$deleteRoom$1) p6).label = (v1_2 - -2147483648);
            }
        }
        kotlin.Result v6_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v6_1);
            IllegalStateException v4_1 = this.g();
            v0_2.label = 1;
            IllegalStateException v4_2 = v4_1.g(p5, v0_2);
            if (v4_2 != v1_1) {
                return v4_2;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                IllegalStateException v4_3 = new IllegalStateException;
                v4_3("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_3;
            } else {
                kotlin.e.b(v6_1);
                return ((kotlin.Result) v6_1).unbox-impl();
            }
        }
    }

    public final Object e(String p1, kotlin.coroutines.c p2)
    {
        return this.g().j(p1, p2);
    }

    public final androidx.lifecycle.LiveData f()
    {
        return this.a;
    }

    public final void h(int p7, int p8)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.main.room.RoomViewModel$loadMoreRoomInfoList$1(this, p7, p8, 0), 3, 0);
        return;
    }

    public final void i()
    {
        this.a.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.main.room.RoomViewModel$refreshRoomInfoList$1(this, 0), 3, 0);
        return;
    }

    public final Object j(com.yunke.home.model.request.RoomInfo p5, String p6, kotlin.coroutines.c p7)
    {
        com.yunke.home.ui.main.room.RoomViewModel$updateRoomName$1 v0_2;
        if (!(p7 instanceof com.yunke.home.ui.main.room.RoomViewModel$updateRoomName$1)) {
            v0_2 = new com.yunke.home.ui.main.room.RoomViewModel$updateRoomName$1(this, p7);
        } else {
            v0_2 = ((com.yunke.home.ui.main.room.RoomViewModel$updateRoomName$1) p7);
            Object v1_2 = ((com.yunke.home.ui.main.room.RoomViewModel$updateRoomName$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.main.room.RoomViewModel$updateRoomName$1) p7).label = (v1_2 - -2147483648);
            }
        }
        kotlin.Result v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v7_1);
            IllegalStateException v4_1 = this.g();
            v0_2.label = 1;
            IllegalStateException v4_2 = v4_1.w(p5, p6, v0_2);
            if (v4_2 != v1_1) {
                return v4_2;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                IllegalStateException v4_3 = new IllegalStateException;
                v4_3("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_3;
            } else {
                kotlin.e.b(v7_1);
                return ((kotlin.Result) v7_1).unbox-impl();
            }
        }
    }

    public final Object k(com.yunke.home.model.request.RoomInfo p5, int p6, kotlin.coroutines.c p7)
    {
        com.yunke.home.ui.main.room.RoomViewModel$updateRoomStatus$1 v0_2;
        if (!(p7 instanceof com.yunke.home.ui.main.room.RoomViewModel$updateRoomStatus$1)) {
            v0_2 = new com.yunke.home.ui.main.room.RoomViewModel$updateRoomStatus$1(this, p7);
        } else {
            v0_2 = ((com.yunke.home.ui.main.room.RoomViewModel$updateRoomStatus$1) p7);
            Object v1_2 = ((com.yunke.home.ui.main.room.RoomViewModel$updateRoomStatus$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.main.room.RoomViewModel$updateRoomStatus$1) p7).label = (v1_2 - -2147483648);
            }
        }
        kotlin.Result v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v7_1);
            IllegalStateException v4_1 = this.g();
            v0_2.label = 1;
            IllegalStateException v4_2 = v4_1.x(p5, p6, v0_2);
            if (v4_2 != v1_1) {
                return v4_2;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                IllegalStateException v4_3 = new IllegalStateException;
                v4_3("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_3;
            } else {
                kotlin.e.b(v7_1);
                return ((kotlin.Result) v7_1).unbox-impl();
            }
        }
    }
}
