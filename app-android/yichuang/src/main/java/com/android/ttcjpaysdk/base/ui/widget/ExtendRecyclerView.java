package com.android.ttcjpaysdk.base.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ExtendRecyclerView extends RecyclerView {
    private ArrayList<FixedViewInfo> mFooterViewInfos;
    private ArrayList<FixedViewInfo> mHeaderViewInfos;
    private int[] mTempPosArray;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class FixedViewInfo {
        public Object data;
        public View view;

        public FixedViewInfo(View view) {
            this.view = view;
        }
    }

    public ExtendRecyclerView(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        this.mHeaderViewInfos = new ArrayList<>();
        this.mFooterViewInfos = new ArrayList<>();
    }

    public ExtendRecyclerView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.mHeaderViewInfos = new ArrayList<>();
        this.mFooterViewInfos = new ArrayList<>();
    }

    public ExtendRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i);
        this.mHeaderViewInfos = new ArrayList<>();
        this.mFooterViewInfos = new ArrayList<>();
    }

    public void addHeaderView(View view, Object obj) {
        FixedViewInfo fixedViewInfo = new FixedViewInfo(view);
        fixedViewInfo.data = obj;
        this.mHeaderViewInfos.add(fixedViewInfo);
        RecyclerView.Adapter adapter = super.getAdapter();
        if (adapter != null) {
            if (!ZeusTransformUtils.instanceOf(HeaderAndFooterRecyclerViewAdapter.class, adapter)) {
                setAdapter(adapter);
            }
            adapter.notifyDataSetChanged();
        }
    }

    public void addHeaderView(View view) {
        addHeaderView(view, null);
    }

    public int getHeaderViewsCount() {
        return this.mHeaderViewInfos.size();
    }

    public boolean removeHeaderView(View view) {
        if (this.mHeaderViewInfos.size() > 0) {
            RecyclerView.Adapter adapter = super.getAdapter();
            r1 = !ZeusTransformUtils.instanceOf(HeaderAndFooterRecyclerViewAdapter.class, adapter) || ((HeaderAndFooterRecyclerViewAdapter) ZeusTransformUtils.preCheckCast(adapter, HeaderAndFooterRecyclerViewAdapter.class, "com.byted.broadcast.lite")).removeHeader(view);
            removeFixedViewInfo(view, this.mHeaderViewInfos);
        }
        return r1;
    }

    private void removeFixedViewInfo(View view, ArrayList<FixedViewInfo> arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((FixedViewInfo) ZeusTransformUtils.preCheckCast(arrayList.get(i), FixedViewInfo.class, "com.byted.broadcast.lite")).view == view) {
                arrayList.remove(i);
                return;
            }
        }
    }

    public void addFooterView(View view, Object obj) {
        FixedViewInfo fixedViewInfo = new FixedViewInfo(view);
        fixedViewInfo.data = obj;
        this.mFooterViewInfos.add(fixedViewInfo);
        RecyclerView.Adapter adapter = super.getAdapter();
        if (adapter != null) {
            if (!ZeusTransformUtils.instanceOf(HeaderAndFooterRecyclerViewAdapter.class, adapter)) {
                setAdapter(adapter);
            }
            adapter.notifyDataSetChanged();
        }
    }

    public void addFooterView(View view) {
        addFooterView(view, null);
    }

    public int getFooterViewsCount() {
        return this.mFooterViewInfos.size();
    }

    public boolean removeFooterView(View view) {
        if (this.mFooterViewInfos.size() > 0) {
            RecyclerView.Adapter adapter = super.getAdapter();
            r1 = !ZeusTransformUtils.instanceOf(HeaderAndFooterRecyclerViewAdapter.class, adapter) || ((HeaderAndFooterRecyclerViewAdapter) ZeusTransformUtils.preCheckCast(adapter, HeaderAndFooterRecyclerViewAdapter.class, "com.byted.broadcast.lite")).removeFooter(view);
            removeFixedViewInfo(view, this.mFooterViewInfos);
        }
        return r1;
    }

    public boolean isHeader(int i) {
        RecyclerView.Adapter adapter = super.getAdapter();
        return ZeusTransformUtils.instanceOf(adapter, HeaderAndFooterRecyclerViewAdapter.class) && ((HeaderAndFooterRecyclerViewAdapter) ZeusTransformUtils.preCheckCast(adapter, HeaderAndFooterRecyclerViewAdapter.class, "com.byted.broadcast.lite")).isHeader(i);
    }

    public boolean isFooter(int i) {
        RecyclerView.Adapter adapter = super.getAdapter();
        return ZeusTransformUtils.instanceOf(adapter, HeaderAndFooterRecyclerViewAdapter.class) && ((HeaderAndFooterRecyclerViewAdapter) ZeusTransformUtils.preCheckCast(adapter, HeaderAndFooterRecyclerViewAdapter.class, "com.byted.broadcast.lite")).isFooter(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        if ((this.mHeaderViewInfos.size() > 0 || this.mFooterViewInfos.size() > 0) && !ZeusTransformUtils.instanceOf(HeaderAndFooterRecyclerViewAdapter.class, adapter)) {
            adapter = new HeaderAndFooterRecyclerViewAdapter(this.mHeaderViewInfos, this.mFooterViewInfos, adapter);
        }
        super.setAdapter(adapter);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public RecyclerView.Adapter getAdapter() {
        RecyclerView.Adapter wrappedAdapter;
        RecyclerView.Adapter adapter = super.getAdapter();
        return (!ZeusTransformUtils.instanceOf(HeaderAndFooterRecyclerViewAdapter.class, adapter) || (wrappedAdapter = ((HeaderAndFooterRecyclerViewAdapter) ZeusTransformUtils.preCheckCast(adapter, HeaderAndFooterRecyclerViewAdapter.class, "com.byted.broadcast.lite")).getWrappedAdapter()) == null) ? adapter : wrappedAdapter;
    }

    public RecyclerView.Adapter getRealAdapter() {
        return super.getAdapter();
    }
}
