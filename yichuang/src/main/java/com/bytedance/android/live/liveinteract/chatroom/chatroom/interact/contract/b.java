package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.live.core.rxutils.autodispose.d;
import com.bytedance.android.live.core.rxutils.autodispose.f;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.livesdk.common.e;

/* compiled from: InteractDialogFragmentBaseContract.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* compiled from: InteractDialogFragmentBaseContract.java */
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class AbstractC0119b<T extends a> extends com.bytedance.android.live.core.f.a implements e {
        protected m.b mDialog;
        protected T mPresenter;
        protected final String mTag = getClass().getName();
        protected final c mDataHolder = c.h();

        public abstract float getHeight();

        public View getLeftButtonView() {
            return null;
        }

        public View getRightButtonView() {
            return null;
        }

        public abstract String getTitle();

        public ViewGroup getTopView() {
            return null;
        }

        public FrameLayout.LayoutParams getTopLayoutParam() {
            return new FrameLayout.LayoutParams(-1, -1);
        }

        public void setPresenter(T t) {
            this.mPresenter = t;
        }

        public String getFragmentTag() {
            return this.mTag;
        }

        public <S> f<S> autoDispose() {
            return d.a(this.mDialog.e());
        }

        public <R> f<R> autoDisposeWithTransformer() {
            return d.a(com.bytedance.android.live.core.rxutils.autodispose.a_.a(this.mDialog.e(), Lifecycle.Event.ON_DESTROY), j.a());
        }
    }

    /* compiled from: InteractDialogFragmentBaseContract.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class a<V extends AbstractC0119b> extends com.bytedance.android.livesdk.common.d {
        protected V mView;
        final String mTag = getClass().getSimpleName();
        protected final c mDataHolder = c.h();

        public a(V v) {
            this.mView = v;
            attach(v);
        }

        public void logThrowable(Throwable th) {
            com.bytedance.android.live.core.b_.a.a(6, this.mTag, th.getStackTrace());
        }

        public <S> f<S> autoDispose() {
            return this.mView.autoDispose();
        }

        public <R> f<R> autoDisposeWithTransformer() {
            return this.mView.autoDisposeWithTransformer();
        }
    }
}
