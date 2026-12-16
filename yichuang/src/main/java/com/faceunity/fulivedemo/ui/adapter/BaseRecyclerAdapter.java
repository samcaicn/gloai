package com.faceunity.fulivedemo.ui.adapter;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.faceunity.fulivedemo.utils.OnMultiClickListener;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class BaseRecyclerAdapter<T> extends RecyclerView.Adapter<BaseViewHolder> {
    private static final int DEFAULT_SELECTED_POSITION = Integer.MIN_VALUE;
    public static final int MULTI_CHOICE_MODE = 2;
    public static final int NO_CHOICE_MODE = 0;
    public static final int SINGLE_CHOICE_MODE = 1;
    public List<T> mData;
    public int mLayoutResId;
    private OnItemClickListener<T> mOnItemClickListener;
    private OnItemLongClickListener<T> mOnItemLongClickListener;
    public int mLastSelected = DEFAULT_SELECTED_POSITION;
    private SparseArray<T> mSelectedItems = new SparseArray<>();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class BaseViewHolder extends RecyclerView.ViewHolder {
        private SparseArray<View> mViews;

        private BaseViewHolder(View view) {
            super(view);
            this.mViews = new SparseArray<>();
        }

        public static BaseViewHolder createViewHolder(ViewGroup viewGroup, int i) {
            return new BaseViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
        }

        public View getItemView() {
            return ((RecyclerView.ViewHolder) this).itemView;
        }

        /* JADX WARN: Incorrect return type in method signature: <T:Landroid/view/View;>(I)TT; */
        public View getViewById(@IdRes int i) {
            View view = this.mViews.get(i);
            if (view != null) {
                return view;
            }
            View findViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(i);
            this.mViews.put(i, findViewById);
            return findViewById;
        }

        public BaseViewHolder setBackground(@IdRes int i, @DrawableRes int i2) {
            getViewById(i).setBackgroundResource(i2);
            return this;
        }

        public BaseViewHolder setEnabled(@IdRes int i, boolean z) {
            getViewById(i).setEnabled(z);
            return this;
        }

        public BaseViewHolder setImageBitmap(@IdRes int i, Bitmap bitmap) {
            View viewById = getViewById(i);
            if (viewById instanceof ImageView) {
                ((ImageView) viewById).setImageBitmap(bitmap);
            }
            return this;
        }

        public BaseViewHolder setImageDrawable(@IdRes int i, Drawable drawable) {
            View viewById = getViewById(i);
            if (viewById instanceof ImageView) {
                ((ImageView) viewById).setImageDrawable(drawable);
            }
            return this;
        }

        public BaseViewHolder setImageResource(@IdRes int i, @DrawableRes int i2) {
            View viewById = getViewById(i);
            if (viewById instanceof ImageView) {
                ((ImageView) viewById).setImageResource(i2);
            }
            return this;
        }

        public BaseViewHolder setOnClickListener(@IdRes int i, View.OnClickListener onClickListener) {
            getViewById(i).setOnClickListener(onClickListener);
            return this;
        }

        public BaseViewHolder setTag(@IdRes int i, Object obj) {
            getViewById(i).setTag(obj);
            return this;
        }

        public BaseViewHolder setText(@IdRes int i, String str) {
            View viewById = getViewById(i);
            if (viewById instanceof TextView) {
                ((TextView) viewById).setText(str);
            }
            return this;
        }

        public BaseViewHolder setTextColor(@IdRes int i, @ColorInt int i2) {
            View viewById = getViewById(i);
            if (viewById instanceof TextView) {
                ((TextView) viewById).setTextColor(i2);
            }
            return this;
        }

        public BaseViewHolder setTextStyle(@IdRes int i, int i2) {
            View viewById = getViewById(i);
            if (viewById instanceof TextView) {
                ((TextView) viewById).setTypeface(null, i2);
            }
            return this;
        }

        public BaseViewHolder setViewSelected(boolean z) {
            getItemView().setSelected(z);
            return this;
        }

        public BaseViewHolder setVisibility(@IdRes int i, int i2) {
            View viewById = getViewById(i);
            if (viewById != null && viewById.getVisibility() != i2) {
                viewById.setVisibility(i2);
            }
            return this;
        }

        public BaseViewHolder setTag(Object obj) {
            getItemView().setTag(obj);
            return this;
        }

        public BaseViewHolder setViewSelected(@IdRes int i, boolean z) {
            getViewById(i).setSelected(z);
            return this;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public @interface ChoiceMode {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class InnerItemLongClickListener implements View.OnLongClickListener {
        private BaseViewHolder mViewHolder;

        public InnerItemLongClickListener(BaseViewHolder baseViewHolder) {
            this.mViewHolder = baseViewHolder;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (BaseRecyclerAdapter.this.mOnItemLongClickListener != null) {
                return BaseRecyclerAdapter.this.mOnItemLongClickListener.onItemLongClick(BaseRecyclerAdapter.this, view, this.mViewHolder.getAdapterPosition());
            }
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class InnerItemViewClickListener extends OnMultiClickListener {
        private BaseViewHolder mViewHolder;

        public InnerItemViewClickListener(BaseViewHolder baseViewHolder) {
            this.mViewHolder = baseViewHolder;
        }

        @Override // com.faceunity.fulivedemo.utils.OnMultiClickListener
        public void onMultiClick(View view) {
            int adapterPosition = this.mViewHolder.getAdapterPosition();
            if (adapterPosition < 0) {
                return;
            }
            int choiceMode = BaseRecyclerAdapter.this.choiceMode();
            Object item = BaseRecyclerAdapter.this.getItem(adapterPosition);
            if (choiceMode == 1) {
                BaseRecyclerAdapter.this.mSelectedItems.put(adapterPosition, item);
                BaseRecyclerAdapter baseRecyclerAdapter = BaseRecyclerAdapter.this;
                if (baseRecyclerAdapter.isValidPosition(baseRecyclerAdapter.mLastSelected)) {
                    BaseRecyclerAdapter baseRecyclerAdapter2 = BaseRecyclerAdapter.this;
                    if (baseRecyclerAdapter2.mLastSelected != adapterPosition) {
                        baseRecyclerAdapter2.mSelectedItems.remove(BaseRecyclerAdapter.this.mLastSelected);
                    }
                }
                BaseRecyclerAdapter baseRecyclerAdapter3 = BaseRecyclerAdapter.this;
                baseRecyclerAdapter3.notifyItemChanged(baseRecyclerAdapter3.mLastSelected);
                BaseRecyclerAdapter.this.notifyItemChanged(adapterPosition);
                BaseRecyclerAdapter.this.mLastSelected = adapterPosition;
            } else if (choiceMode == 2) {
                if (!view.isSelected()) {
                    BaseRecyclerAdapter.this.mSelectedItems.put(adapterPosition, item);
                } else {
                    BaseRecyclerAdapter.this.mSelectedItems.remove(adapterPosition);
                }
                BaseRecyclerAdapter.this.notifyItemChanged(adapterPosition);
            }
            if (BaseRecyclerAdapter.this.mOnItemClickListener != null) {
                BaseRecyclerAdapter.this.mOnItemClickListener.onItemClick(BaseRecyclerAdapter.this, view, adapterPosition);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface OnItemClickListener<T> {
        void onItemClick(BaseRecyclerAdapter<T> baseRecyclerAdapter, View view, int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface OnItemLongClickListener<T> {
        boolean onItemLongClick(BaseRecyclerAdapter<T> baseRecyclerAdapter, View view, int i);
    }

    public BaseRecyclerAdapter(@NonNull List<T> list, @LayoutRes int i) {
        this.mData = list;
        this.mLayoutResId = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isValidPosition(int i) {
        return i >= 0 && i < this.mData.size();
    }

    public void add(@NonNull T t) {
        this.mData.add(t);
        notifyItemInserted(lastIndexOf(t));
    }

    public void addAll(@NonNull List<T> list) {
        this.mData.addAll(list);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            notifyItemInserted(indexOf(it.next()));
        }
    }

    public abstract void bindViewHolder(BaseViewHolder baseViewHolder, T t);

    @ChoiceMode
    public int choiceMode() {
        return 1;
    }

    public void clearMultiItemSelected() {
        int size = this.mSelectedItems.size();
        for (int i = 0; i < size; i++) {
            int indexOf = indexOf(this.mSelectedItems.valueAt(i));
            if (indexOf >= 0) {
                notifyItemChanged(indexOf);
            }
        }
        this.mSelectedItems.clear();
    }

    public void clearSingleItemSelected() {
        this.mSelectedItems.clear();
        if (isValidPosition(this.mLastSelected)) {
            notifyItemChanged(this.mLastSelected);
        }
        this.mLastSelected = DEFAULT_SELECTED_POSITION;
    }

    public List<T> getData() {
        return this.mData;
    }

    @Nullable
    public T getItem(@IntRange(from = 0) int i) {
        if (isValidPosition(i)) {
            return this.mData.get(i);
        }
        return null;
    }

    public int getItemCount() {
        return this.mData.size();
    }

    public OnItemClickListener<T> getOnItemClickListener() {
        return this.mOnItemClickListener;
    }

    public SparseArray<T> getSelectedItems() {
        return this.mSelectedItems;
    }

    public void handleSelectedState(BaseViewHolder baseViewHolder, T t, boolean z) {
        baseViewHolder.setViewSelected(z);
    }

    public int indexOf(@NonNull T t) {
        return this.mData.indexOf(t);
    }

    public boolean isAllItemSelected() {
        return this.mSelectedItems.size() == this.mData.size();
    }

    public int lastIndexOf(@NonNull T t) {
        return this.mData.lastIndexOf(t);
    }

    public void remove(@NonNull T t) {
        int indexOf = indexOf(t);
        if (isValidPosition(indexOf)) {
            this.mSelectedItems.remove(indexOf);
            this.mData.remove(indexOf);
            notifyItemRemoved(indexOf);
        }
    }

    public void removeAll() {
        this.mData.clear();
        this.mSelectedItems.clear();
        notifyDataSetChanged();
    }

    public void replaceAll(@NonNull List<T> list) {
        this.mSelectedItems.clear();
        this.mData.clear();
        this.mData.addAll(list);
        this.mLastSelected = DEFAULT_SELECTED_POSITION;
        notifyDataSetChanged();
    }

    public void setAllItemSelected() {
        if (choiceMode() == 2) {
            for (T t : this.mData) {
                int indexOf = indexOf(t);
                this.mSelectedItems.put(indexOf, t);
                notifyItemChanged(indexOf);
            }
        }
    }

    public void setItemSelected(@NonNull T t) {
        int i = this.mLastSelected;
        int indexOf = indexOf(t);
        this.mLastSelected = indexOf;
        if (indexOf >= 0) {
            this.mSelectedItems.put(indexOf, t);
            notifyItemChanged(this.mLastSelected);
        }
        if (i != this.mLastSelected) {
            this.mSelectedItems.remove(i);
        }
        if (i >= 0) {
            notifyItemChanged(i);
        }
    }

    public void setItemsSelected(@NonNull List<T> list) {
        if (list.size() > 0) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                setItemSelected((BaseRecyclerAdapter<T>) it.next());
            }
        }
    }

    public void setOnItemClickListener(OnItemClickListener<T> onItemClickListener) {
        this.mOnItemClickListener = onItemClickListener;
    }

    public void setOnItemLongClickListener(OnItemLongClickListener<T> onItemLongClickListener) {
        this.mOnItemLongClickListener = onItemLongClickListener;
    }

    public void update(@NonNull T t) {
        int indexOf = indexOf(t);
        if (indexOf >= 0) {
            this.mData.set(indexOf, t);
            if (this.mSelectedItems.get(indexOf) != null) {
                this.mSelectedItems.put(indexOf, t);
            }
            notifyItemChanged(indexOf);
        }
    }

    public void onBindViewHolder(@NonNull BaseViewHolder baseViewHolder, int i) {
        T t = this.mData.get(i);
        bindViewHolder(baseViewHolder, t);
        int choiceMode = choiceMode();
        if (choiceMode == 1) {
            handleSelectedState(baseViewHolder, t, i == this.mLastSelected);
        } else if (choiceMode == 2) {
            handleSelectedState(baseViewHolder, t, this.mSelectedItems.get(i) != null);
        }
    }

    @NonNull
    public BaseViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        BaseViewHolder createViewHolder = BaseViewHolder.createViewHolder(viewGroup, this.mLayoutResId);
        View itemView = createViewHolder.getItemView();
        itemView.setOnClickListener(new InnerItemViewClickListener(createViewHolder));
        itemView.setOnLongClickListener(new InnerItemLongClickListener(createViewHolder));
        return createViewHolder;
    }

    public void add(@IntRange(from = 0) int i, @NonNull T t) {
        this.mData.add(i, t);
        notifyItemInserted(i);
    }

    public void remove(@IntRange(from = 0) int i) {
        if (isValidPosition(i)) {
            this.mData.remove(i);
            this.mSelectedItems.remove(i);
            notifyItemRemoved(i);
        }
    }

    public void update(@IntRange(from = 0) int i, @NonNull T t) {
        this.mData.set(i, t);
        if (this.mSelectedItems.get(i) != null) {
            this.mSelectedItems.put(i, t);
        }
        notifyItemChanged(i);
    }

    public void setItemSelected(@IntRange(from = 0) int i) {
        if (isValidPosition(i)) {
            setItemSelected((BaseRecyclerAdapter<T>) this.mData.get(i));
        }
    }
}
