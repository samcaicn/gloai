package com.bytedance.android.live.liveinteract.plantform.base;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.multianchor.g.g;
import com.bytedance.android.live.liveinteract.plantform.a.h.c;
import java.util.List;

/* compiled from: ILinkUserInfoCenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface h<T extends c> {

    /* compiled from: ILinkUserInfoCenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a<T extends c> implements b<T> {
        public void onApplicantListChanged(List<User> list) {
        }

        public void onInviteeListChanged(List<User> list) {
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.a.h.b
        public void onLockListChanged(List<g> list) {
        }

        public void onOnlineAndWaitingListChanged(List<T> list) {
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.a.h.b
        public void onOnlineListChanged(List<T> list) {
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.a.h.b
        public void onPreOnlineListChanged(List<T> list) {
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.a.h.b
        public void onTicketUpdated(String str, long j) {
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.a.h.b
        public void onUserLeaved(String str, String str2) {
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.a.h.b
        public void onUserStateChanged(String str, String str2, boolean z) {
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.a.h.b
        public void onWaitingListChanged(List<T> list, int i) {
        }
    }

    /* compiled from: ILinkUserInfoCenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b<T extends c> {
        void onLockListChanged(List<g> list);

        void onOnlineListChanged(List<T> list);

        void onPreOnlineListChanged(List<T> list);

        void onTicketUpdated(String str, long j);

        void onUserLeaved(String str, String str2);

        void onUserStateChanged(String str, String str2, boolean z);

        void onWaitingListChanged(List<T> list, int i);
    }

    /* compiled from: ILinkUserInfoCenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface c {
        User a();
    }

    /* compiled from: ILinkUserInfoCenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class d implements b<com.bytedance.android.live.liveinteract.plantform.model.d> {
        public void onApplicantListChanged(List<User> list) {
        }

        public void onInviteeListChanged(List<User> list) {
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.a.h.b
        public void onLockListChanged(List<g> list) {
        }

        public void onOnlineAndWaitingListChanged(List<com.bytedance.android.live.liveinteract.plantform.model.d> list) {
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.a.h.b
        public void onOnlineListChanged(List<com.bytedance.android.live.liveinteract.plantform.model.d> list) {
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.a.h.b
        public void onPreOnlineListChanged(List<com.bytedance.android.live.liveinteract.plantform.model.d> list) {
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.a.h.b
        public void onTicketUpdated(String str, long j) {
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.a.h.b
        public void onUserLeaved(String str, String str2) {
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.a.h.b
        public void onUserStateChanged(String str, String str2, boolean z) {
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.a.h.b
        public void onWaitingListChanged(List<com.bytedance.android.live.liveinteract.plantform.model.d> list, int i) {
        }
    }

    int a(int i);

    T a(String str, String str2);

    void a();

    void a(b<T> bVar);

    void a(String str);

    void a(String str, String str2, int i);

    void a(List<g> list);

    void a(boolean z);

    User b(String str);

    T b(String str, String str2);

    void b();

    void b(b<T> bVar);

    User c(String str);

    List<T> c();

    String d(String str);

    List<T> d();

    int e(String str);

    List<T> e();

    void f();

    boolean f(String str);

    void g();

    void g(String str);

    void h();

    int i();
}
