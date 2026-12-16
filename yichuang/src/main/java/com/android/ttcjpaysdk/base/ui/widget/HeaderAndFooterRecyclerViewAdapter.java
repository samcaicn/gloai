package com.android.ttcjpaysdk.base.ui.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.android.ttcjpaysdk.base.ui.widget.ExtendRecyclerView;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HeaderAndFooterRecyclerViewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static final int TYPE_FOOTER_VIEW = -2000;
    private static final int TYPE_HEADER_VIEW = -1000;
    private RecyclerView.AdapterDataObserver mDataObserver;
    private List<ExtendRecyclerView.FixedViewInfo> mFooterViewInfos;
    private List<ExtendRecyclerView.FixedViewInfo> mHeaderViewInfos;
    private RecyclerView.Adapter<RecyclerView.ViewHolder> mInnerAdapter;
    protected RecyclerView mOwnerRecyclerView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static class HeaderViewHolder extends RecyclerView.ViewHolder {
        HeaderViewHolder(View view) {
            super(view);
        }
    }

    public HeaderAndFooterRecyclerViewAdapter(RecyclerView.Adapter adapter) {
        this(null, null, adapter);
    }

    public HeaderAndFooterRecyclerViewAdapter(List<ExtendRecyclerView.FixedViewInfo> list, List<ExtendRecyclerView.FixedViewInfo> list2, RecyclerView.Adapter adapter) {
        List<ExtendRecyclerView.FixedViewInfo> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<ExtendRecyclerView.FixedViewInfo> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        this.mDataObserver = new RecyclerView.AdapterDataObserver() { // from class: com.android.ttcjpaysdk.base.ui.widget.HeaderAndFooterRecyclerViewAdapter.1
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                HeaderAndFooterRecyclerViewAdapter.this.notifyDataSetChanged();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeChanged(int i, int i2) {
                HeaderAndFooterRecyclerViewAdapter headerAndFooterRecyclerViewAdapter = HeaderAndFooterRecyclerViewAdapter.this;
                headerAndFooterRecyclerViewAdapter.notifyItemRangeChanged(i + headerAndFooterRecyclerViewAdapter.getHeaderViewsCount(), i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeChanged(int i, int i2, Object obj) {
                HeaderAndFooterRecyclerViewAdapter headerAndFooterRecyclerViewAdapter = HeaderAndFooterRecyclerViewAdapter.this;
                headerAndFooterRecyclerViewAdapter.notifyItemRangeChanged(i + headerAndFooterRecyclerViewAdapter.getHeaderViewsCount(), i2, obj);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeInserted(int i, int i2) {
                HeaderAndFooterRecyclerViewAdapter headerAndFooterRecyclerViewAdapter = HeaderAndFooterRecyclerViewAdapter.this;
                headerAndFooterRecyclerViewAdapter.notifyItemRangeInserted(i + headerAndFooterRecyclerViewAdapter.getHeaderViewsCount(), i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeRemoved(int i, int i2) {
                HeaderAndFooterRecyclerViewAdapter headerAndFooterRecyclerViewAdapter = HeaderAndFooterRecyclerViewAdapter.this;
                headerAndFooterRecyclerViewAdapter.notifyItemRangeRemoved(i + headerAndFooterRecyclerViewAdapter.getHeaderViewsCount(), i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeMoved(int i, int i2, int i3) {
                int headerViewsCount = HeaderAndFooterRecyclerViewAdapter.this.getHeaderViewsCount();
                HeaderAndFooterRecyclerViewAdapter.this.notifyItemRangeChanged(i + headerViewsCount, i2 + headerViewsCount + i3);
            }
        };
        if (list3 == null) {
            this.mHeaderViewInfos = new ArrayList();
        } else {
            this.mHeaderViewInfos = list3;
        }
        if (list4 == null) {
            this.mFooterViewInfos = new ArrayList();
        } else {
            this.mFooterViewInfos = list4;
        }
        setAdapter(adapter);
    }

    public void setAdapter(RecyclerView.Adapter<RecyclerView.ViewHolder> adapter) {
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter2 = this.mInnerAdapter;
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(this.mDataObserver);
        }
        this.mInnerAdapter = adapter;
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.mDataObserver);
        }
        notifyDataSetChanged();
    }

    public RecyclerView.Adapter getWrappedAdapter() {
        return this.mInnerAdapter;
    }

    public void addHeader(View view) {
        if (view == null) {
            throw new IllegalArgumentException("header view is null.");
        }
        this.mHeaderViewInfos.add(new ExtendRecyclerView.FixedViewInfo(view));
        notifyDataSetChanged();
    }

    public void addFooter(View view) {
        if (view == null) {
            throw new IllegalArgumentException("footer view is null.");
        }
        this.mFooterViewInfos.add(new ExtendRecyclerView.FixedViewInfo(view));
        notifyDataSetChanged();
    }

    public boolean removeHeader(View view) {
        if (this.mHeaderViewInfos.size() <= 0) {
            return false;
        }
        boolean removeFixedViewInfo = removeFixedViewInfo(view, this.mHeaderViewInfos);
        if (!removeFixedViewInfo) {
            return removeFixedViewInfo;
        }
        CJPayBasicUtils.detachFromParent(view);
        notifyDataSetChanged();
        return removeFixedViewInfo;
    }

    public boolean removeFooter(View view) {
        if (this.mFooterViewInfos.size() <= 0) {
            return false;
        }
        boolean removeFixedViewInfo = removeFixedViewInfo(view, this.mFooterViewInfos);
        if (!removeFixedViewInfo) {
            return removeFixedViewInfo;
        }
        CJPayBasicUtils.detachFromParent(view);
        notifyDataSetChanged();
        return removeFixedViewInfo;
    }

    private boolean removeFixedViewInfo(View view, List<ExtendRecyclerView.FixedViewInfo> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        int size = list2.size();
        for (int i = 0; i < size; i++) {
            if (((ExtendRecyclerView.FixedViewInfo) ZeusTransformUtils.preCheckCast(list2.get(i), ExtendRecyclerView.FixedViewInfo.class, "com.byted.broadcast.lite")).view == view) {
                list2.remove(i);
                return true;
            }
        }
        return false;
    }

    public int getHeaderViewsCount() {
        return this.mHeaderViewInfos.size();
    }

    public int getFooterViewsCount() {
        return this.mFooterViewInfos.size();
    }

    public boolean isHeader(int i) {
        return i < getHeaderViewsCount();
    }

    public boolean isFooter(int i) {
        int itemCount = getItemCount();
        return itemCount - getFooterViewsCount() <= i && i < itemCount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i < getFooterViewsCount() + TYPE_FOOTER_VIEW) {
            return new HeaderViewHolder(wrapHeaderOrFooter(((ExtendRecyclerView.FixedViewInfo) ZeusTransformUtils.preCheckCast(this.mFooterViewInfos.get(i + 2000), ExtendRecyclerView.FixedViewInfo.class, "com.byted.broadcast.lite")).view));
        }
        if (i < getHeaderViewsCount() - 1000) {
            return new HeaderViewHolder(wrapHeaderOrFooter(((ExtendRecyclerView.FixedViewInfo) ZeusTransformUtils.preCheckCast(this.mHeaderViewInfos.get(i + 1000), ExtendRecyclerView.FixedViewInfo.class, "com.byted.broadcast.lite")).view));
        }
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.mInnerAdapter;
        if (adapter != null) {
            return adapter.onCreateViewHolder(viewGroup, i);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (this.mInnerAdapter == null) {
            return;
        }
        int headerViewsCount = getHeaderViewsCount();
        if (i >= headerViewsCount && i < this.mInnerAdapter.getItemCount() + headerViewsCount) {
            this.mInnerAdapter.onBindViewHolder(viewHolder, i - headerViewsCount);
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
        if (ZeusTransformUtils.instanceOf(layoutParams, StaggeredGridLayoutManager.LayoutParams.class)) {
            ((StaggeredGridLayoutManager.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, StaggeredGridLayoutManager.LayoutParams.class, "com.byted.broadcast.lite")).setFullSpan(true);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<Object> list) {
        List<Object> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (this.mInnerAdapter == null) {
            super.onBindViewHolder(viewHolder, i, list2);
            return;
        }
        int headerViewsCount = getHeaderViewsCount();
        if (i >= headerViewsCount && i < this.mInnerAdapter.getItemCount() + headerViewsCount) {
            this.mInnerAdapter.onBindViewHolder(viewHolder, i - headerViewsCount, list2);
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
        if (ZeusTransformUtils.instanceOf(layoutParams, StaggeredGridLayoutManager.LayoutParams.class)) {
            ((StaggeredGridLayoutManager.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, StaggeredGridLayoutManager.LayoutParams.class, "com.byted.broadcast.lite")).setFullSpan(true);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        int headerViewsCount = getHeaderViewsCount() + getFooterViewsCount();
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.mInnerAdapter;
        return headerViewsCount + (adapter != null ? adapter.getItemCount() : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.mInnerAdapter;
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        int headerViewsCount = getHeaderViewsCount();
        if (i < headerViewsCount) {
            return i - 1000;
        }
        if (headerViewsCount > i || i >= headerViewsCount + itemCount) {
            return ((i + TYPE_FOOTER_VIEW) - headerViewsCount) - itemCount;
        }
        int itemViewType = this.mInnerAdapter.getItemViewType(i - headerViewsCount);
        if (itemViewType >= 0) {
            return itemViewType;
        }
        throw new IllegalArgumentException("Your adapter's itemViewType must >= 0");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        this.mOwnerRecyclerView = recyclerView;
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.mInnerAdapter;
        if (adapter != null) {
            adapter.onAttachedToRecyclerView(recyclerView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.mOwnerRecyclerView = null;
        super.onDetachedFromRecyclerView(recyclerView);
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.mInnerAdapter;
        if (adapter != null) {
            adapter.onDetachedFromRecyclerView(recyclerView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        if (!ZeusTransformUtils.instanceOf(HeaderViewHolder.class, viewHolder)) {
            RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.mInnerAdapter;
            if (adapter != null) {
                adapter.onViewRecycled(viewHolder);
                return;
            }
            return;
        }
        super.onViewRecycled(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public boolean onFailedToRecycleView(RecyclerView.ViewHolder viewHolder) {
        if (!ZeusTransformUtils.instanceOf(HeaderViewHolder.class, viewHolder)) {
            RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.mInnerAdapter;
            return adapter != null && adapter.onFailedToRecycleView(viewHolder);
        }
        return super.onFailedToRecycleView(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        if (!ZeusTransformUtils.instanceOf(HeaderViewHolder.class, viewHolder)) {
            RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.mInnerAdapter;
            if (adapter != null) {
                adapter.onViewAttachedToWindow(viewHolder);
                return;
            }
            return;
        }
        super.onViewAttachedToWindow(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        if (!ZeusTransformUtils.instanceOf(HeaderViewHolder.class, viewHolder)) {
            RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.mInnerAdapter;
            if (adapter != null) {
                adapter.onViewDetachedFromWindow(viewHolder);
                return;
            }
            return;
        }
        super.onViewDetachedFromWindow(viewHolder);
    }

    private View wrapHeaderOrFooter(View view) {
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        RecyclerView recyclerView = this.mOwnerRecyclerView;
        if (recyclerView != null && recyclerView.getLayoutManager() != null) {
            layoutParams = this.mOwnerRecyclerView.getLayoutManager().generateLayoutParams(layoutParams);
        }
        CJPayBasicUtils.detachFromParent(view);
        FrameLayout frameLayout = new FrameLayout((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        frameLayout.addView(view);
        frameLayout.setLayoutParams(layoutParams);
        return frameLayout;
    }
}
