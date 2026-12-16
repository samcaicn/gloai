package com.oplus.widget;

import android.app.Activity;
import android.app.ActivityManagerNative;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.os.RemoteException;
import android.os.UserHandle;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import com.android.internal.app.IntentForwarderActivity;
import com.oplus.resolver.IOplusResolverGridItemClickListener;
import com.oplus.resolver.OplusGalleryPagerAdapterHelper;
import com.oplus.resolver.OplusResolverInfoHelper;
import com.oplus.resolver.OplusResolverPinnedUtil;
import java.util.List;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusResolverPagerAdapter extends OplusPagerAdapter implements IOplusResolverGridItemClickListener {
    public static int COLUMN_SIZE = 4;
    private static final int COLUMN_SIZE_DEFAULT = 4;
    private static final int COLUMN_SIZE_MODULUS = 2;
    private static final int COLUMN_SIZE_SPECIAL = 3;
    private static final int DEFAULT_CHECK_DP_WIDTH = 360;
    public static final String KEY_FOLDING_MODE = "oplus_system_folding_mode";
    public static final String TAG = "OplusResolverPagerAdapter";
    private Activity mActivity;
    private IntentSender mChosenComponentSender;
    private Context mContext;
    private boolean mIsChecked;
    private boolean mIsChooserCtsTest;
    private Intent mOriginIntent;
    private OplusGalleryPagerAdapterHelper mPagerAdapterHelper;
    private int mPagerSize;
    private int mPlaceholderCount;
    private List<ResolveInfo> mRiList;
    private boolean mSafeForwardingMode;

    @Deprecated
    public OplusResolverPagerAdapter(Context context, List<OplusGridView> listOplusGridView, List<ResolveInfo> riList, int pagecount, Intent intent, CheckBox checkbox, Dialog alertDialog, boolean safeForwardingMode) {
        this.mPagerSize = COLUMN_SIZE;
        this.mIsChecked = false;
        this.mActivity = (Activity) context;
        this.mContext = context;
        this.mRiList = riList;
        this.mOriginIntent = intent;
        this.mSafeForwardingMode = safeForwardingMode;
        this.mPagerAdapterHelper = new OplusGalleryPagerAdapterHelper(context, alertDialog);
        this.mPagerAdapterHelper.setOplusResolverItemEventListener(this);
        updatePageSize(false, null);
        if (checkbox != null) {
            checkbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.oplus.widget.OplusResolverPagerAdapter$$ExternalSyntheticLambda1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    OplusResolverPagerAdapter.this.lambda$new$0(compoundButton, z);
                }
            });
        }
        OplusResolverInfoHelper.getInstance(context).sortGalleryPinnedList(riList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(CompoundButton buttonView, boolean isChecked) {
        this.mIsChecked = isChecked;
    }

    public OplusResolverPagerAdapter(Context context, List<ResolveInfo> riList, Intent intent, CheckBox checkbox, boolean safeForwardingMode) {
        this(false, null, context, riList, intent, checkbox, safeForwardingMode);
    }

    public OplusResolverPagerAdapter(boolean workProfile, UserHandle userHandle, Context context, List<ResolveInfo> riList, Intent intent, CheckBox checkbox, boolean safeForwardingMode) {
        this.mPagerSize = COLUMN_SIZE;
        this.mIsChecked = false;
        this.mActivity = (Activity) context;
        this.mContext = context;
        this.mRiList = riList;
        this.mOriginIntent = intent;
        this.mSafeForwardingMode = safeForwardingMode;
        this.mPagerAdapterHelper = new OplusGalleryPagerAdapterHelper(context, null);
        this.mPagerAdapterHelper.setOplusResolverItemEventListener(this);
        updatePageSize(workProfile, userHandle);
        if (checkbox != null) {
            checkbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.oplus.widget.OplusResolverPagerAdapter$$ExternalSyntheticLambda0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    OplusResolverPagerAdapter.this.lambda$new$1(compoundButton, z);
                }
            });
        }
        resetColumnSize();
        OplusResolverInfoHelper.getInstance(context).sortGalleryPinnedList(riList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(CompoundButton buttonView, boolean isChecked) {
        this.mIsChecked = isChecked;
    }

    @Override // com.oplus.widget.OplusPagerAdapter
    public int getCount() {
        return (int) Math.ceil(this.mRiList.size() / this.mPagerSize);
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

    public void updatePageSize(boolean workProfile) {
        updatePageSize(workProfile, null);
    }

    private void resetColumnSize() {
        COLUMN_SIZE = 4;
        this.mPagerAdapterHelper.setColumnSize(COLUMN_SIZE);
    }

    public void updatePageSize(boolean workProfile, UserHandle userHandle) {
        Configuration cfg = this.mContext.getResources().getConfiguration();
        resetColumnSize();
        boolean isMainScreen = false;
        try {
            isMainScreen = Settings.Global.getInt(this.mActivity.getContentResolver(), "oplus_system_folding_mode") == 1;
        } catch (Settings.SettingNotFoundException e) {
            Log.e("OplusResolverPagerAdapter", "get value error" + e);
        }
        Log.d("OplusResolverPagerAdapter", "updatePageSize isMainScreen" + isMainScreen);
        if (isMainScreen) {
            if (cfg.orientation == 2 && this.mActivity.isInMultiWindowMode()) {
                this.mPagerSize = COLUMN_SIZE;
            } else {
                if (cfg.screenWidthDp < 360) {
                    COLUMN_SIZE = 3;
                }
                this.mPagerSize = COLUMN_SIZE * 2;
            }
        } else if (cfg.orientation != 2 && !this.mActivity.isInMultiWindowMode()) {
            this.mPagerSize = COLUMN_SIZE * 2;
        } else {
            this.mPagerSize = COLUMN_SIZE;
        }
        if (workProfile) {
            this.mPagerSize += COLUMN_SIZE;
        }
        this.mPagerAdapterHelper.updateUserHandle(userHandle);
        this.mPagerAdapterHelper.setColumnSize(COLUMN_SIZE);
    }

    @Override // com.oplus.resolver.IOplusResolverGridItemClickListener
    public void onItemClick(int pagerNumber, int position) {
        OnItemClick((this.mPagerSize * pagerNumber) + position);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0126, code lost:
    
        if (r0 != null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x012c, code lost:
    
        if (r0.hasNext() == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x012e, code lost:
    
        r11 = r0.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0138, code lost:
    
        if (r11.match(r10) < 0) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x013a, code lost:
    
        r12 = r11.getPort();
        r13 = r11.getHost();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0142, code lost:
    
        if (r12 < 0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0144, code lost:
    
        r14 = java.lang.Integer.toString(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x014a, code lost:
    
        r3.addDataAuthority(r13, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0149, code lost:
    
        r14 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x014f, code lost:
    
        r11 = r7.filter.pathsIterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0155, code lost:
    
        if (r11 == null) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0157, code lost:
    
        r12 = r10.getPath();
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x015b, code lost:
    
        if (r12 == null) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0161, code lost:
    
        if (r11.hasNext() == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0163, code lost:
    
        r13 = r11.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x016d, code lost:
    
        if (r13.match(r12) == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x016f, code lost:
    
        r3.addDataPath(r13.getPath(), r13.getType());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void OnItemClick(int r18) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.widget.OplusResolverPagerAdapter.OnItemClick(int):void");
    }

    @Override // com.oplus.resolver.IOplusResolverGridItemClickListener
    public void onItemLongClick(int pagerNumber, int position, View icon) {
        if (this.mOplusResolverItemEventListener != null) {
            this.mOplusResolverItemEventListener.onItemLongClick((this.mPagerSize * pagerNumber) + position, icon);
        } else if (this.mRiList.size() > (this.mPagerSize * pagerNumber) + position) {
            new OplusResolverPinnedUtil(this.mContext, this.mRiList).showTargetDetails(icon, this.mRiList.get((this.mPagerSize * pagerNumber) + position));
        } else {
            Log.e("OplusResolverPagerAdapter", "onItemLongClick error size:" + this.mRiList.size() + "  " + (this.mPagerSize * pagerNumber) + position);
        }
    }

    @Override // com.oplus.resolver.IOplusResolverGridItemClickListener
    public void onItemLongClick(int pagerNumber, int position) {
        OnItemLongClick((this.mPagerSize * pagerNumber) + position);
    }

    public void OnItemLongClick(int position) {
        if (this.mOplusResolverItemEventListener != null) {
            this.mOplusResolverItemEventListener.OnItemLongClick(position);
        }
    }

    @Deprecated
    public void unRegister() {
        this.mPagerAdapterHelper.unRegister();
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

    private Intent getReplacementIntent(ResolveInfo resolveInfo, Intent defIntent) {
        if (resolveInfo.targetUserId == -2) {
            return defIntent;
        }
        ActivityInfo aInfo = resolveInfo.activityInfo;
        if (aInfo.name.equals(IntentForwarderActivity.FORWARD_INTENT_TO_PARENT) || aInfo.name.equals(IntentForwarderActivity.FORWARD_INTENT_TO_MANAGED_PROFILE)) {
            Intent result = Intent.createChooser(defIntent, null);
            result.putExtra("android.intent.extra.AUTO_LAUNCH_SINGLE_CHOICE", false);
            return result;
        }
        return defIntent;
    }

    @Override // com.oplus.widget.OplusPagerAdapter
    public void notifyDataSetChanged() {
        OplusResolverInfoHelper.getInstance(this.mContext).sortGalleryPinnedList(this.mRiList);
        super.notifyDataSetChanged();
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
}
