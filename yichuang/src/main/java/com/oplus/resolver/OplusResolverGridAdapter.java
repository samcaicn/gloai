package com.oplus.resolver;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.internal.widget.RecyclerView;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.util.OplusChangeTextUtil;
import com.oplus.widget.OplusItem;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusResolverGridAdapter extends RecyclerView.Adapter<GridViewHolder> {
    private static final int DEFAULT_TYPE = 0;
    private static final int NEARBY_TYPE = 2;
    private static final int OSHARE_TYPE = 1;
    private final int mAppNameSize;
    private final Context mContext;
    private int mCurrentPagerNumber;
    private int mMoreIconIndex = -1;
    private final OplusOShareManager mOShareManager;
    private final int mOffsetWidth;
    private IOplusResolverGridItemClickListener mOnItemClickListener;
    private int mPagerNumber;
    private List<OplusItem> oplusItems;

    public OplusResolverGridAdapter(Context context, OplusOShareManager oShareManager) {
        this.mContext = context;
        this.mOShareManager = oShareManager;
        this.mOffsetWidth = context.getResources().getDimensionPixelSize(201654468);
        int textSize = context.getResources().getDimensionPixelSize(201654341);
        float fontScale = context.getResources().getConfiguration().fontScale;
        this.mAppNameSize = (int) OplusChangeTextUtil.getSuitableFontSize(textSize, fontScale, 2);
    }

    public void setOnItemClickListener(IOplusResolverGridItemClickListener listener) {
        this.mOnItemClickListener = listener;
    }

    public GridViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        if (viewType == 1) {
            View item = LayoutInflater.from(parent.getContext()).inflate(201917467, parent, false);
            return new GridViewHolder(item);
        }
        if (viewType == 2) {
            View item2 = LayoutInflater.from(parent.getContext()).inflate(201917502, parent, false);
            return new GridViewHolder(item2);
        }
        View item3 = LayoutInflater.from(parent.getContext()).inflate(201917467, parent, false);
        return new GridViewHolder(item3);
    }

    public void onBindViewHolder(final GridViewHolder holder, final int position) {
        int i;
        if (this.oplusItems == null || this.oplusItems.size() <= position) {
            return;
        }
        ViewGroup.LayoutParams params = holder.mLayout.getLayoutParams();
        Resources resources = this.mContext.getResources();
        if (OplusResolverPagerAdapter.COLUMN_SIZE >= 4) {
            i = 201654472;
        } else {
            i = 201654473;
        }
        params.width = resources.getDimensionPixelSize(i);
        holder.mLayout.setLayoutParams(params);
        holder.mIcon.setImageDrawable(this.oplusItems.get(position).getIcon());
        String packageName = updateOShareNameToIos(this.oplusItems.get(position).getLabel(), this.oplusItems.get(position).getPackageName());
        String resolverName = updateOShareNameToIos(this.oplusItems.get(position).getText(), this.oplusItems.get(position).getPackageName());
        holder.mPackageNameTx.setTextSize(0, this.mAppNameSize);
        holder.mResolverNameTx.setTextSize(0, this.mAppNameSize);
        int itemType = getItemViewType(position);
        boolean nearbyType = itemType == 2;
        boolean oShareType = itemType == 1;
        if (TextUtils.isEmpty(packageName) && TextUtils.isEmpty(resolverName)) {
            if (holder.mPackageNameTx.getVisibility() != 4) {
                holder.mPackageNameTx.setVisibility(4);
            }
            if (holder.mResolverNameTx.getVisibility() != 4) {
                holder.mResolverNameTx.setVisibility(4);
            }
        } else if (!TextUtils.isEmpty(packageName) && TextUtils.isEmpty(resolverName)) {
            if (holder.mPackageNameTx.getVisibility() != 0) {
                holder.mPackageNameTx.setVisibility(0);
            }
            if (holder.mResolverNameTx.getVisibility() != 4) {
                holder.mResolverNameTx.setVisibility(4);
            }
            holder.mPackageNameTx.setText(packageName);
        } else if (TextUtils.isEmpty(packageName) && !TextUtils.isEmpty(resolverName)) {
            if (holder.mPackageNameTx.getVisibility() != 0) {
                holder.mPackageNameTx.setVisibility(0);
            }
            if (holder.mResolverNameTx.getVisibility() != 4) {
                holder.mResolverNameTx.setVisibility(4);
            }
            holder.mPackageNameTx.setText(resolverName);
        } else {
            if (holder.mPackageNameTx.getVisibility() != 0) {
                holder.mPackageNameTx.setVisibility(0);
            }
            if (!nearbyType && !oShareType) {
                if (holder.mResolverNameTx.getVisibility() != 0) {
                    holder.mResolverNameTx.setVisibility(0);
                }
                holder.mPackageNameTx.setText(packageName);
                holder.mResolverNameTx.setText(resolverName);
            } else {
                if (holder.mResolverNameTx.getVisibility() != 4) {
                    holder.mResolverNameTx.setVisibility(4);
                }
                holder.mPackageNameTx.setText(resolverName);
            }
        }
        if (!nearbyType) {
            holder.mPackageNameTx.setCompoundDrawablesRelativeWithIntrinsicBounds(this.oplusItems.get(position).isPinned() ? this.mContext.getResources().getDrawable(201851000) : null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.resolver.OplusResolverGridAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OplusResolverGridAdapter.this.lambda$onBindViewHolder$0(position, view);
            }
        });
        holder.mIcon.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.resolver.OplusResolverGridAdapter$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OplusResolverGridAdapter.this.lambda$onBindViewHolder$1(position, view);
            }
        });
        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.oplus.resolver.OplusResolverGridAdapter$$ExternalSyntheticLambda2
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                boolean lambda$onBindViewHolder$2;
                lambda$onBindViewHolder$2 = OplusResolverGridAdapter.this.lambda$onBindViewHolder$2(position, holder, view);
                return lambda$onBindViewHolder$2;
            }
        });
        holder.mIcon.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.oplus.resolver.OplusResolverGridAdapter$$ExternalSyntheticLambda3
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                boolean lambda$onBindViewHolder$3;
                lambda$onBindViewHolder$3 = OplusResolverGridAdapter.this.lambda$onBindViewHolder$3(position, holder, view);
                return lambda$onBindViewHolder$3;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(int position, View view) {
        if (this.mOnItemClickListener != null) {
            this.mOnItemClickListener.onItemClick(this.mPagerNumber, position);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$1(int position, View view) {
        if (this.mOnItemClickListener != null) {
            this.mOnItemClickListener.onItemClick(this.mPagerNumber, position);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onBindViewHolder$2(int position, GridViewHolder holder, View view) {
        if (this.mOnItemClickListener != null) {
            this.mOnItemClickListener.onItemLongClick(this.mPagerNumber, position);
            this.mOnItemClickListener.onItemLongClick(this.mPagerNumber, position, holder.mIcon);
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onBindViewHolder$3(int position, GridViewHolder holder, View view) {
        if (this.mOnItemClickListener != null) {
            this.mOnItemClickListener.onItemLongClick(this.mPagerNumber, position);
            this.mOnItemClickListener.onItemLongClick(this.mPagerNumber, position, holder.mIcon);
            return true;
        }
        return true;
    }

    private String updateOShareNameToIos(String name, String packageName) {
        if (packageName == null || ((!packageName.equals(OplusOShareUtil.ONE_PLUS_OSHARE_PKG) && !packageName.equals(OplusOShareUtil.COLOROS_OSHARE_PKG)) || TextUtils.isEmpty(name))) {
            return name;
        }
        boolean isExport = OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.resolver_share_email");
        if (isExport && OplusBuildSdkVersionUtils.checkVersionAboveV() && (OplusBuildSdkVersionUtils.isOnePlusDevice() || OplusBuildSdkVersionUtils.checkFristVersionAboveU())) {
            return this.mContext.getString(201589282);
        }
        return name;
    }

    public int getItemCount() {
        if (this.oplusItems == null) {
            return 0;
        }
        return this.mMoreIconIndex != -1 ? this.mMoreIconIndex + 1 : this.oplusItems.size();
    }

    public int getItemViewType(int position) {
        ComponentName nearbyCN;
        String packageName = this.oplusItems.get(position).getPackageName();
        if (OplusOShareUtil.isOsharePackage(this.mContext, packageName)) {
            return 1;
        }
        if (position == 0 && this.mPagerNumber == 0 && (nearbyCN = NearbyUtil.getNearbySharingComponent(this.mContext)) != null && nearbyCN.getPackageName() != null && nearbyCN.getPackageName().equals(packageName)) {
            return 2;
        }
        return 0;
    }

    public void setOplusItems(List<OplusItem> oplusItems) {
        this.oplusItems = oplusItems;
    }

    public void setPagerNumber(int pagerNumber) {
        this.mPagerNumber = pagerNumber;
    }

    public void setCurrentPagerNumber(int pagerNumber) {
        this.mCurrentPagerNumber = pagerNumber;
    }

    public void startMoreAnimation(int iconIndex) {
        this.mMoreIconIndex = iconIndex;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.oplus.resolver.OplusResolverGridAdapter$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                OplusResolverGridAdapter.this.lambda$startMoreAnimation$4();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startMoreAnimation$4() {
        int old = this.mMoreIconIndex + 1;
        this.mMoreIconIndex = -1;
        notifyItemRangeInserted(old, getItemCount());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class GridViewHolder extends RecyclerView.ViewHolder {
        ImageView mIcon;
        LinearLayout mLayout;
        TextView mPackageNameTx;
        TextView mResolverNameTx;

        public GridViewHolder(View itemView) {
            super(itemView);
            this.mIcon = (ImageView) itemView.findViewById(201457675);
            this.mPackageNameTx = (TextView) itemView.findViewById(R.id.text1);
            this.mResolverNameTx = (TextView) itemView.findViewById(201457676);
            this.mLayout = (LinearLayout) itemView.findViewById(201457809);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class OplusBuildSdkVersionUtils {
        private static final String ONE_PLUS_DEVICE_BRAND = "OnePlus";
        private static final String TAG = "OplusBuildSdkVersionUtils";

        OplusBuildSdkVersionUtils() {
        }

        public static boolean checkVersionInU() {
            return false;
        }

        public static boolean checkVersionAboveV() {
            return true;
        }

        public static boolean checkFristVersionAboveU() {
            return Build.VERSION.DEVICE_INITIAL_SDK_INT >= 34;
        }

        public static boolean isOnePlusDevice() {
            try {
                boolean isOnePlusDevice = ONE_PLUS_DEVICE_BRAND.equalsIgnoreCase(Build.BRAND);
                return isOnePlusDevice;
            } catch (Exception e) {
                Log.e(TAG, "isBrandPlus e:" + e.getMessage());
                return false;
            }
        }
    }
}
