package com.oplus.resolver;

import android.app.Activity;
import android.app.ActivityManagerNative;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import com.oplus.widget.OplusGridView;
import com.oplus.widget.OplusItem;
import com.oplus.widget.OplusPagerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusResolverPagerAdapter extends OplusPagerAdapter implements IOplusResolverGridItemClickListener {
    public static int COLUMN_SIZE = 4;
    public static final int COLUMN_SIZE_DEFAULT = 4;
    public static final int COLUMN_SIZE_FOR_CTS = 8;
    private static final int COLUMN_SIZE_MODULUS = 2;
    private static final int COLUMN_SIZE_SPECIAL = 3;
    public static final int COLUMN_SIZE_TABLET = 5;
    private static final int DEFAULT_CHECK_DP_WIDTH = 360;
    private static final int DEFAULT_CHECK_SCREEN_WIDTH = 640;
    private static final int DEFAULT_EXPORT_CHECK_DP_HEIGHT = 534;
    private static final int DEFAULT_INSIDE_CHECK_DP_HEIGHT = 458;
    public static final String KEY_FOLDING_MODE = "oplus_system_folding_mode";
    public static final String TAG = "OplusResolverPagerAdapter";
    private Activity mActivity;
    private IntentSender mChosenComponentSender;
    private Context mContext;
    private Intent mOriginIntent;
    private OplusResolverPagerAdapterHelper mPagerAdapterHelper;
    private int mPlaceholderCount;
    private List<ResolveInfo> mRiList;
    private boolean mSafeForwardingMode;
    private int mPagerSize = COLUMN_SIZE;
    private boolean mIsChecked = false;

    public OplusResolverPagerAdapter(boolean workProfile, UserHandle userHandle, Context context, List<ResolveInfo> riList, Intent intent, CheckBox checkbox, boolean safeForwardingMode) {
        this.mActivity = (Activity) context;
        this.mContext = context;
        this.mRiList = riList;
        this.mOriginIntent = intent;
        this.mSafeForwardingMode = safeForwardingMode;
        this.mPagerAdapterHelper = new OplusResolverPagerAdapterHelper(context, null);
        this.mPagerAdapterHelper.setOplusResolverItemEventListener(this);
        updatePageSize(workProfile, userHandle);
        if (checkbox != null) {
            checkbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.oplus.resolver.OplusResolverPagerAdapter$$ExternalSyntheticLambda0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    OplusResolverPagerAdapter.this.lambda$new$0(compoundButton, z);
                }
            });
        }
        resetColumnSize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(CompoundButton buttonView, boolean isChecked) {
        this.mIsChecked = isChecked;
    }

    @Override // com.oplus.widget.OplusPagerAdapter
    public int getCount() {
        int iconCount;
        if (this.mRiList == null || this.mRiList.isEmpty()) {
            iconCount = this.mPlaceholderCount;
        } else if (this.mPagerAdapterHelper.isNeedMoreIcon()) {
            iconCount = this.mPagerAdapterHelper.getMoreIconTotalPosition() + 1;
        } else {
            iconCount = this.mRiList.size();
        }
        int result = (int) Math.ceil(iconCount / this.mPagerSize);
        if (result > 1 || iconCount > COLUMN_SIZE) {
            this.mPagerAdapterHelper.setColumnSize(COLUMN_SIZE);
        } else {
            this.mPagerAdapterHelper.setColumnSize(iconCount);
        }
        return result;
    }

    @Override // com.oplus.widget.OplusPagerAdapter
    public boolean isViewFromObject(View view, Object object) {
        return view == object;
    }

    @Override // com.oplus.widget.OplusPagerAdapter
    public Object instantiateItem(ViewGroup container, int position) {
        List<OplusItem> appInfo = this.mPagerAdapterHelper.loadBitmap(this.mOriginIntent, this.mRiList, position, this.mPagerSize, this.mPlaceholderCount);
        onInstantiateDataFinished(position, appInfo);
        View child = this.mPagerAdapterHelper.createPagerView(appInfo, position, this.mPagerSize);
        container.addView(child);
        return child;
    }

    @Override // com.oplus.widget.OplusPagerAdapter
    public void destroyItem(ViewGroup container, int position, Object object) {
        container.removeView((View) object);
    }

    @Override // com.oplus.widget.OplusPagerAdapter
    public int getItemPosition(Object object) {
        return -2;
    }

    public void onInstantiateDataFinished(int pagerNumber, List<OplusItem> appList) {
        OplusGridView gridView = new OplusGridView(this.mContext);
        OplusItem[][] items = this.mPagerAdapterHelper.listToArray(appList);
        gridView.setAppInfo(items);
        loadBitmap(pagerNumber, gridView);
    }

    public void updatePageSize() {
        updatePageSize(false, null);
    }

    private void resetColumnSize() {
        COLUMN_SIZE = 4;
        this.mPagerAdapterHelper.setColumnSize(COLUMN_SIZE);
    }

    public void updatePageSize(boolean workProfile, UserHandle userHandle) {
        Configuration cfg = this.mContext.getResources().getConfiguration();
        resetColumnSize();
        int panelWidth = OplusResolverUtils.calculateResponsiveUIPanelWidth(this.mActivity);
        COLUMN_SIZE = OplusResolverUtils.calculateColumnCount(this.mActivity, panelWidth);
        int rowSize = OplusResolverUtils.calculateRowCount(cfg);
        this.mPagerSize = COLUMN_SIZE * rowSize;
        if (workProfile) {
            this.mPagerSize += COLUMN_SIZE;
        }
        this.mPagerAdapterHelper.updateUserHandle(userHandle);
        this.mPagerAdapterHelper.setColumnSize(COLUMN_SIZE);
    }

    public void updateNeedMoreIcon(Intent intent) {
        this.mPagerAdapterHelper.updateNeedMoreIcon(intent, this.mRiList.size());
    }

    public boolean isMoreIconPositionAndClick(int position) {
        boolean isMoreIconPosition = this.mPagerAdapterHelper.isMoreIconPosition(position);
        if (isMoreIconPosition) {
            this.mPagerAdapterHelper.clickMoreIcon();
            notifyDataSetChanged();
        }
        return isMoreIconPosition;
    }

    public int getMoreIconTotalPosition() {
        return this.mPagerAdapterHelper.getMoreIconTotalPosition();
    }

    public void setPlaceholderCount(int placeholderCount) {
        this.mPlaceholderCount = placeholderCount;
    }

    @Override // com.oplus.resolver.IOplusResolverGridItemClickListener
    public void onItemClick(int pagerNumber, int position) {
        OnItemClick((this.mPagerSize * pagerNumber) + position);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x010e, code lost:
    
        if (r0 != null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0114, code lost:
    
        if (r0.hasNext() == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0116, code lost:
    
        r10 = r0.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0120, code lost:
    
        if (r10.match(r9) < 0) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0122, code lost:
    
        r11 = r10.getPort();
        r12 = r10.getHost();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x012a, code lost:
    
        if (r11 < 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x012c, code lost:
    
        r13 = java.lang.Integer.toString(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0132, code lost:
    
        r3.addDataAuthority(r12, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0131, code lost:
    
        r13 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0137, code lost:
    
        r10 = r6.filter.pathsIterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x013d, code lost:
    
        if (r10 == null) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x013f, code lost:
    
        r11 = r9.getPath();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0143, code lost:
    
        if (r11 == null) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0149, code lost:
    
        if (r10.hasNext() == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x014b, code lost:
    
        r12 = r10.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0155, code lost:
    
        if (r12.match(r11) == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0157, code lost:
    
        r3.addDataPath(r12.getPath(), r12.getType());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void OnItemClick(int r18) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.resolver.OplusResolverPagerAdapter.OnItemClick(int):void");
    }

    @Override // com.oplus.resolver.IOplusResolverGridItemClickListener
    public void onItemLongClick(int pagerNumber, int position) {
        OnItemLongClick((this.mPagerSize * pagerNumber) + position);
    }

    @Override // com.oplus.resolver.IOplusResolverGridItemClickListener
    public void onItemLongClick(int pagerNumber, int position, View icon) {
        if (this.mOplusResolverItemEventListener != null) {
            this.mOplusResolverItemEventListener.onItemLongClick((this.mPagerSize * pagerNumber) + position, icon);
        }
    }

    public void OnItemLongClick(int position) {
        if (this.mOplusResolverItemEventListener != null) {
            this.mOplusResolverItemEventListener.OnItemLongClick(position);
        }
    }

    @Deprecated
    public void unRegister() {
    }

    private static boolean isInLockTaskMode() {
        try {
            return ActivityManagerNative.getDefault().isInLockTaskMode();
        } catch (RemoteException e) {
            return false;
        }
    }

    private void safelyStartActivity(Intent intent, Activity activity, boolean safeForwardingMode) {
        String launchedFromPackage;
        if (!safeForwardingMode) {
            try {
                activity.startActivity(intent);
                onActivityStarted(intent);
                return;
            } catch (RuntimeException e) {
                e.printStackTrace();
                return;
            }
        }
        try {
            activity.startActivityAsCaller(intent, null, false, -10000);
            onActivityStarted(intent);
        } catch (RuntimeException e2) {
            try {
                launchedFromPackage = ActivityManagerNative.getDefault().getLaunchedFromPackage(activity.getActivityToken());
            } catch (RemoteException e3) {
                launchedFromPackage = "??";
            }
            Log.d("OplusResolverPagerAdapter", " safelyStartActivity : " + launchedFromPackage);
        }
    }

    private void onActivityStarted(Intent intent) {
        ComponentName target;
        if (this.mChosenComponentSender != null && (target = intent.getComponent()) != null) {
            Intent fillIn = new Intent().putExtra("android.intent.extra.CHOSEN_COMPONENT", target);
            try {
                this.mChosenComponentSender.sendIntent(this.mContext, -1, fillIn, null, null);
            } catch (IntentSender.SendIntentException e) {
            }
        }
    }

    @Deprecated
    public void loadBitmap(int pagerNumber, OplusGridView gridView) {
    }

    public void setChosenComponentSender(IntentSender is) {
        this.mChosenComponentSender = is;
    }

    public void updateIntent(Intent intent) {
        this.mOriginIntent = intent;
    }

    public void clearDrawableCache() {
        if (this.mPagerAdapterHelper != null) {
            this.mPagerAdapterHelper.clearDrawableCache();
        }
    }
}
