package com.bytedance.ies.xelement.viewpager;

import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ReversingAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001!B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0017J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u000eH\u0016J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0006\u0010\u0018\u001a\u00020\u0001J\u0018\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0017J\u0018\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0010H\u0016J \u0010\u001d\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0017J \u0010\u001d\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u000e\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u0005J\b\u0010 \u001a\u00020\nH\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/bytedance/ies/xelement/viewpager/ReversingAdapter;", "Landroidx/viewpager/widget/PagerAdapter;", "mDelegete", "(Landroid/support/v4/view/PagerAdapter;)V", "isRtl", "", "()Z", "setRtl", "(Z)V", "destroyItem", "", "container", "Landroid/view/View;", "position", "", "object", "", "Landroid/view/ViewGroup;", "getCount", "getItemPosition", "getPageTitle", "", "getPageWidth", "", "getmDelegete", "instantiateItem", "isViewFromObject", "view", "o", "setPrimaryItem", "setmIsRtl", "mIsRtl", "superNotifyDataSetChanged", "MyDataSetObserver", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.viewpager.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ReversingAdapter extends PagerAdapter {
    private boolean a;
    private final PagerAdapter b;

    public ReversingAdapter(PagerAdapter pagerAdapter) {
        l.d(pagerAdapter, "mDelegete");
        this.b = pagerAdapter;
        pagerAdapter.registerDataSetObserver((DataSetObserver) ZeusTransformUtils.preCheckCast(new a(this), DataSetObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: a, reason: from getter */
    public final PagerAdapter getB() {
        return this.b;
    }

    public void destroyItem(ViewGroup container, int position, Object object) {
        l.d(container, "container");
        l.d(object, "object");
        if (this.a) {
            position = (getCount() - position) - 1;
        }
        this.b.destroyItem(container, position, object);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        super.notifyDataSetChanged();
    }

    @Deprecated(message = "")
    public void destroyItem(View container, int position, Object object) {
        l.d(container, "container");
        l.d(object, "object");
        if (this.a) {
            position = (getCount() - position) - 1;
        }
        this.b.destroyItem(container, position, object);
    }

    public int getItemPosition(Object object) {
        l.d(object, "object");
        int itemPosition = this.b.getItemPosition(object);
        if (!this.a) {
            return itemPosition;
        }
        if (itemPosition == -1 || itemPosition == -2) {
            return -2;
        }
        return (getCount() - itemPosition) - 1;
    }

    public CharSequence getPageTitle(int position) {
        if (this.a) {
            position = (getCount() - position) - 1;
        }
        return this.b.getPageTitle(position);
    }

    public float getPageWidth(int position) {
        if (this.a) {
            position = (getCount() - position) - 1;
        }
        return this.b.getPageWidth(position);
    }

    public int getCount() {
        return this.b.getCount();
    }

    public Object instantiateItem(ViewGroup container, int position) {
        l.d(container, "container");
        if (this.a) {
            position = (getCount() - position) - 1;
        }
        Object instantiateItem = this.b.instantiateItem(container, position);
        l.b(instantiateItem, "mDelegete.instantiateItem(container, position)");
        return instantiateItem;
    }

    @Deprecated(message = "")
    public Object instantiateItem(View container, int position) {
        l.d(container, "container");
        if (this.a) {
            position = (getCount() - position) - 1;
        }
        Object instantiateItem = this.b.instantiateItem(container, position);
        l.b(instantiateItem, "mDelegete.instantiateItem(container, position)");
        return instantiateItem;
    }

    public void setPrimaryItem(ViewGroup container, int position, Object object) {
        l.d(container, "container");
        l.d(object, "object");
        if (this.a) {
            position = (getCount() - position) - 1;
        }
        this.b.setPrimaryItem(container, position, object);
    }

    @Deprecated(message = "")
    public void setPrimaryItem(View container, int position, Object object) {
        l.d(container, "container");
        l.d(object, "object");
        if (this.a) {
            position = (getCount() - position) - 1;
        }
        this.b.setPrimaryItem(container, position, object);
    }

    public boolean isViewFromObject(View view, Object o) {
        l.d(view, "view");
        l.d(o, "o");
        return this.b.isViewFromObject(view, o);
    }

    public final void a(boolean z) {
        this.a = z;
        notifyDataSetChanged();
    }

    /* compiled from: ReversingAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/bytedance/ies/xelement/viewpager/ReversingAdapter$MyDataSetObserver;", "Landroid/database/DataSetObserver;", "mParent", "Lcom/bytedance/ies/xelement/viewpager/ReversingAdapter;", "(Lcom/bytedance/ies/xelement/viewpager/ReversingAdapter;)V", "getMParent", "()Lcom/bytedance/ies/xelement/viewpager/ReversingAdapter;", "onChanged", "", "onInvalidated", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.viewpager.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static final class a extends DataSetObserver {
        private final ReversingAdapter a;

        public a(ReversingAdapter reversingAdapter) {
            l.d(reversingAdapter, "mParent");
            this.a = reversingAdapter;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ReversingAdapter reversingAdapter = this.a;
            if (reversingAdapter != null) {
                reversingAdapter.b();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            onChanged();
        }
    }
}
