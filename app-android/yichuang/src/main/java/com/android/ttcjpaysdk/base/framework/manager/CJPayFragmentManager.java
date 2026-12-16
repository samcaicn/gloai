package com.android.ttcjpaysdk.base.framework.manager;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.android.ttcjpaysdk.base.framework.BaseFragment;
import com.android.ttcjpaysdk.base.utils.CJPayActivityUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: CJPayFragmentManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 &2\u00020\u0001:\u0002&'B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0002J\u001a\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0018\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0018\u0010\u0018\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0012\u001a\u00020\u0013J\u001a\u0010\u0018\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0006\u0010\u0019\u001a\u00020\rJ\n\u0010\u001a\u001a\u0004\u0018\u00010\tH\u0002J\n\u0010\u001b\u001a\u0004\u0018\u00010\tH\u0002J\u0010\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\tH\u0002J\u001a\u0010\u001d\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u001a\u0010\u001e\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010 \u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0012\u0010 \u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0002J\u0006\u0010!\u001a\u00020\u0005J \u0010\"\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005J \u0010%\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/android/ttcjpaysdk/base/framework/manager/CJPayFragmentManager;", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "contentResId", "", "(Landroid/support/v4/app/FragmentActivity;I)V", "stack", "Ljava/util/Stack;", "Lcom/android/ttcjpaysdk/base/framework/manager/CJPayFragmentManager$FragmentRecord;", "transaction", "Landroidx/fragment/app/FragmentTransaction;", "addFragment", "", "record", "executeAnimation", "anim", "finishAllFragment", "isDoAnim", "", "finishFragment", "fragment", "Landroidx/fragment/app/Fragment;", "finishFragmentRightNow", "hideFragment", "onBackPressed", "peekStack", "popStack", "pushStack", "removeFragment", "removeFragmentRightNow", "searchStack", "showFragment", "size", "startFragment", "inAnim", "outAnim", "startFragmentWithoutRemoveAnim", "Companion", "FragmentRecord", "base-framework_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayFragmentManager {
    private static int ANIM_NONE;
    private final FragmentActivity activity;
    private final int contentResId;
    private final Stack<FragmentRecord> stack;
    private FragmentTransaction transaction;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ANIM_HORIZONTAL = 1;
    private static int ANIM_VERTICAL = 2;
    private static int ANIM_FADE = 3;

    public CJPayFragmentManager(FragmentActivity fragmentActivity, int i) {
        FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite");
        l.d(fragmentActivity2, "activity");
        this.activity = fragmentActivity2;
        this.contentResId = i;
        this.stack = new Stack<>();
    }

    /* compiled from: CJPayFragmentManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/android/ttcjpaysdk/base/framework/manager/CJPayFragmentManager$Companion;", "", "()V", "ANIM_FADE", "", "getANIM_FADE", "()I", "setANIM_FADE", "(I)V", "ANIM_HORIZONTAL", "getANIM_HORIZONTAL", "setANIM_HORIZONTAL", "ANIM_NONE", "getANIM_NONE", "setANIM_NONE", "ANIM_VERTICAL", "getANIM_VERTICAL", "setANIM_VERTICAL", "base-framework_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final int getANIM_NONE() {
            return CJPayFragmentManager.ANIM_NONE;
        }

        public final void setANIM_NONE(int i) {
            CJPayFragmentManager.ANIM_NONE = i;
        }

        public final int getANIM_HORIZONTAL() {
            return CJPayFragmentManager.ANIM_HORIZONTAL;
        }

        public final void setANIM_HORIZONTAL(int i) {
            CJPayFragmentManager.ANIM_HORIZONTAL = i;
        }

        public final int getANIM_VERTICAL() {
            return CJPayFragmentManager.ANIM_VERTICAL;
        }

        public final void setANIM_VERTICAL(int i) {
            CJPayFragmentManager.ANIM_VERTICAL = i;
        }

        public final int getANIM_FADE() {
            return CJPayFragmentManager.ANIM_FADE;
        }

        public final void setANIM_FADE(int i) {
            CJPayFragmentManager.ANIM_FADE = i;
        }
    }

    public final void startFragment(Fragment fragment, int inAnim, int outAnim) {
        if (fragment == null) {
            return;
        }
        int searchStack = searchStack(fragment);
        if (searchStack == -1) {
            FragmentRecord fragmentRecord = new FragmentRecord(fragment, inAnim, outAnim);
            addFragment(fragmentRecord);
            pushStack(fragmentRecord);
            return;
        }
        if (searchStack == 1 || searchStack <= 1 || 1 > searchStack) {
            return;
        }
        int i = 1;
        while (true) {
            if (1 <= i && searchStack > i) {
                FragmentRecord popStack = popStack();
                if (i == 1) {
                    removeFragment(popStack, true);
                } else {
                    removeFragment(popStack, false);
                }
            } else if (i == searchStack) {
                showFragment(peekStack());
            }
            if (i == searchStack) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void startFragmentWithoutRemoveAnim(Fragment fragment, int inAnim, int outAnim) {
        if (fragment == null) {
            return;
        }
        int searchStack = searchStack(fragment);
        if (searchStack == -1) {
            FragmentRecord fragmentRecord = new FragmentRecord(fragment, inAnim, outAnim);
            addFragment(fragmentRecord);
            pushStack(fragmentRecord);
        } else {
            if (searchStack == 1 || searchStack <= 1 || 1 > searchStack) {
                return;
            }
            int i = 1;
            while (true) {
                if (1 <= i && searchStack > i) {
                    removeFragment(popStack(), false);
                } else if (i == searchStack) {
                    showFragment(peekStack());
                }
                if (i == searchStack) {
                    return;
                } else {
                    i++;
                }
            }
        }
    }

    public final void finishFragment(Fragment fragment) {
        l.d(fragment, "fragment");
        if (searchStack(fragment) == 1) {
            removeFragment(popStack(), true);
            FragmentRecord peekStack = peekStack();
            if (peekStack != null) {
                showFragment(peekStack);
            }
        }
    }

    public final void finishFragmentRightNow(Fragment fragment, boolean isDoAnim) {
        l.d(fragment, "fragment");
        if (searchStack(fragment) == 1) {
            removeFragmentRightNow(popStack(), isDoAnim);
            FragmentRecord peekStack = peekStack();
            if (peekStack != null) {
                showFragment(peekStack);
            }
        }
    }

    public final void finishAllFragment(boolean isDoAnim) {
        FragmentRecord peekStack = peekStack();
        if (peekStack != null) {
            while (!this.stack.isEmpty()) {
                FragmentRecord popStack = popStack();
                if (l.a(peekStack, popStack)) {
                    removeFragment(popStack, isDoAnim);
                } else {
                    removeFragment(popStack, false);
                }
            }
        }
    }

    public final void finishAllFragment(boolean isDoAnim, int anim) {
        FragmentRecord peekStack = peekStack();
        if (peekStack != null) {
            while (!this.stack.isEmpty()) {
                FragmentRecord popStack = popStack();
                if (popStack != null) {
                    popStack.setOutAnim(anim);
                }
                if (l.a(peekStack, popStack)) {
                    removeFragment(popStack, isDoAnim);
                } else {
                    removeFragment(popStack, false);
                }
            }
        }
    }

    public final void onBackPressed() {
        if (this.stack.isEmpty()) {
            return;
        }
        removeFragment(popStack(), true);
        FragmentRecord peekStack = peekStack();
        if (peekStack != null) {
            showFragment(peekStack);
        }
    }

    private final void hideFragment(FragmentRecord record, boolean isDoAnim) {
        int outAnim;
        if (record != null) {
            try {
                FragmentActivity fragmentActivity = this.activity;
                if (fragmentActivity != null) {
                    this.transaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
                    if (isDoAnim && record.getFragment() != null) {
                        Fragment fragment = record.getFragment();
                        if (fragment == null) {
                            throw new u("null cannot be cast to non-null type com.android.ttcjpaysdk.base.framework.BaseFragment");
                        }
                        if (((BaseFragment) ZeusTransformUtils.preCheckCast(fragment, BaseFragment.class, "com.byted.broadcast.lite")).getOutAnim() != -1) {
                            Fragment fragment2 = record.getFragment();
                            if (fragment2 == null) {
                                throw new u("null cannot be cast to non-null type com.android.ttcjpaysdk.base.framework.BaseFragment");
                            }
                            outAnim = ((BaseFragment) ZeusTransformUtils.preCheckCast(fragment2, BaseFragment.class, "com.byted.broadcast.lite")).getOutAnim();
                        } else {
                            outAnim = record.getOutAnim();
                        }
                        executeAnimation(outAnim, this.transaction);
                    }
                    FragmentTransaction fragmentTransaction = this.transaction;
                    if (fragmentTransaction != null) {
                        fragmentTransaction.hide(record.getFragment());
                    }
                    FragmentTransaction fragmentTransaction2 = this.transaction;
                    if (fragmentTransaction2 != null) {
                        fragmentTransaction2.commitAllowingStateLoss();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void hideFragment(Fragment fragment) {
        if (fragment != null) {
            try {
                FragmentActivity fragmentActivity = this.activity;
                if (fragmentActivity != null) {
                    FragmentTransaction beginTransaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
                    this.transaction = beginTransaction;
                    if (beginTransaction != null) {
                        beginTransaction.hide(fragment);
                    }
                    FragmentTransaction fragmentTransaction = this.transaction;
                    if (fragmentTransaction != null) {
                        fragmentTransaction.commitAllowingStateLoss();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void hideFragment(Fragment fragment, boolean isDoAnim) {
        if (fragment != null && searchStack(fragment) == 1) {
            hideFragment(peekStack(), isDoAnim);
        }
    }

    public final void showFragment(Fragment fragment) {
        if (fragment != null && searchStack(fragment) == 1) {
            showFragment(peekStack());
        }
    }

    private final void showFragment(FragmentRecord record) {
        int inAnim;
        if (record != null) {
            try {
                FragmentActivity fragmentActivity = this.activity;
                if (fragmentActivity != null) {
                    this.transaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
                    if (record.getFragment() != null) {
                        Fragment fragment = record.getFragment();
                        if (fragment == null) {
                            throw new u("null cannot be cast to non-null type com.android.ttcjpaysdk.base.framework.BaseFragment");
                        }
                        if (((BaseFragment) ZeusTransformUtils.preCheckCast(fragment, BaseFragment.class, "com.byted.broadcast.lite")).getInAnim() != -1) {
                            Fragment fragment2 = record.getFragment();
                            if (fragment2 == null) {
                                throw new u("null cannot be cast to non-null type com.android.ttcjpaysdk.base.framework.BaseFragment");
                            }
                            inAnim = ((BaseFragment) ZeusTransformUtils.preCheckCast(fragment2, BaseFragment.class, "com.byted.broadcast.lite")).getInAnim();
                        } else {
                            inAnim = record.getInAnim();
                        }
                        executeAnimation(inAnim, this.transaction);
                    }
                    FragmentTransaction fragmentTransaction = this.transaction;
                    if (fragmentTransaction != null) {
                        fragmentTransaction.show(record.getFragment());
                    }
                    FragmentTransaction fragmentTransaction2 = this.transaction;
                    if (fragmentTransaction2 != null) {
                        fragmentTransaction2.commitAllowingStateLoss();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private final void addFragment(FragmentRecord record) {
        int inAnim;
        if (record != null) {
            try {
                FragmentActivity fragmentActivity = this.activity;
                if (fragmentActivity != null) {
                    this.transaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
                    if (record.getFragment() != null) {
                        Fragment fragment = record.getFragment();
                        if (fragment == null) {
                            throw new u("null cannot be cast to non-null type com.android.ttcjpaysdk.base.framework.BaseFragment");
                        }
                        if (((BaseFragment) ZeusTransformUtils.preCheckCast(fragment, BaseFragment.class, "com.byted.broadcast.lite")).getInAnim() != -1) {
                            Fragment fragment2 = record.getFragment();
                            if (fragment2 == null) {
                                throw new u("null cannot be cast to non-null type com.android.ttcjpaysdk.base.framework.BaseFragment");
                            }
                            inAnim = ((BaseFragment) ZeusTransformUtils.preCheckCast(fragment2, BaseFragment.class, "com.byted.broadcast.lite")).getInAnim();
                        } else {
                            inAnim = record.getInAnim();
                        }
                        executeAnimation(inAnim, this.transaction);
                    }
                    FragmentTransaction fragmentTransaction = this.transaction;
                    if (fragmentTransaction != null) {
                        fragmentTransaction.add(this.contentResId, record.getFragment());
                    }
                    FragmentTransaction fragmentTransaction2 = this.transaction;
                    if (fragmentTransaction2 != null) {
                        fragmentTransaction2.commitAllowingStateLoss();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private final void removeFragment(FragmentRecord record, boolean isDoAnim) {
        int outAnim;
        if (record != null) {
            try {
                FragmentActivity fragmentActivity = this.activity;
                if (fragmentActivity != null) {
                    this.transaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
                    if (isDoAnim && record.getFragment() != null) {
                        Fragment fragment = record.getFragment();
                        if (fragment == null) {
                            throw new u("null cannot be cast to non-null type com.android.ttcjpaysdk.base.framework.BaseFragment");
                        }
                        if (((BaseFragment) ZeusTransformUtils.preCheckCast(fragment, BaseFragment.class, "com.byted.broadcast.lite")).getOutAnim() != -1) {
                            Fragment fragment2 = record.getFragment();
                            if (fragment2 == null) {
                                throw new u("null cannot be cast to non-null type com.android.ttcjpaysdk.base.framework.BaseFragment");
                            }
                            outAnim = ((BaseFragment) ZeusTransformUtils.preCheckCast(fragment2, BaseFragment.class, "com.byted.broadcast.lite")).getOutAnim();
                        } else {
                            outAnim = record.getOutAnim();
                        }
                        executeAnimation(outAnim, this.transaction);
                    }
                    FragmentTransaction fragmentTransaction = this.transaction;
                    if (fragmentTransaction != null) {
                        fragmentTransaction.remove(record.getFragment());
                    }
                    FragmentTransaction fragmentTransaction2 = this.transaction;
                    if (fragmentTransaction2 != null) {
                        fragmentTransaction2.commitAllowingStateLoss();
                    }
                    record.setFragment((Fragment) ZeusTransformUtils.preCheckCast((Object) null, Fragment.class, "com.byted.broadcast.lite"));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private final void removeFragmentRightNow(FragmentRecord record, boolean isDoAnim) {
        int outAnim;
        if (record != null) {
            try {
                FragmentActivity fragmentActivity = this.activity;
                if (fragmentActivity != null) {
                    this.transaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
                    if (isDoAnim && record.getFragment() != null) {
                        Fragment fragment = record.getFragment();
                        if (fragment == null) {
                            throw new u("null cannot be cast to non-null type com.android.ttcjpaysdk.base.framework.BaseFragment");
                        }
                        if (((BaseFragment) ZeusTransformUtils.preCheckCast(fragment, BaseFragment.class, "com.byted.broadcast.lite")).getOutAnim() != -1) {
                            Fragment fragment2 = record.getFragment();
                            if (fragment2 == null) {
                                throw new u("null cannot be cast to non-null type com.android.ttcjpaysdk.base.framework.BaseFragment");
                            }
                            outAnim = ((BaseFragment) ZeusTransformUtils.preCheckCast(fragment2, BaseFragment.class, "com.byted.broadcast.lite")).getOutAnim();
                        } else {
                            outAnim = record.getOutAnim();
                        }
                        executeAnimation(outAnim, this.transaction);
                    }
                    FragmentTransaction fragmentTransaction = this.transaction;
                    if (fragmentTransaction != null) {
                        fragmentTransaction.remove(record.getFragment());
                    }
                    FragmentTransaction fragmentTransaction2 = this.transaction;
                    if (fragmentTransaction2 != null) {
                        fragmentTransaction2.commitNowAllowingStateLoss();
                    }
                    record.setFragment((Fragment) ZeusTransformUtils.preCheckCast((Object) null, Fragment.class, "com.byted.broadcast.lite"));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private final void executeAnimation(int anim, FragmentTransaction transaction) {
        if (anim == ANIM_NONE) {
            return;
        }
        if (anim == ANIM_HORIZONTAL) {
            CJPayActivityUtils.executeFragmentAddOrRemoveAnimation(transaction);
        } else if (anim == ANIM_VERTICAL) {
            CJPayActivityUtils.executeFragmentAddOrRemovePopupAnimation(transaction);
        } else if (anim == ANIM_FADE) {
            CJPayActivityUtils.executeFragmentAddOrRemoveDialogAnimation(transaction);
        }
    }

    private final FragmentRecord peekStack() {
        if (this.stack.empty()) {
            return null;
        }
        return (FragmentRecord) ZeusTransformUtils.preCheckCast(this.stack.peek(), FragmentRecord.class, "com.byted.broadcast.lite");
    }

    private final FragmentRecord popStack() {
        if (this.stack.empty()) {
            return null;
        }
        return (FragmentRecord) ZeusTransformUtils.preCheckCast(this.stack.pop(), FragmentRecord.class, "com.byted.broadcast.lite");
    }

    private final void pushStack(FragmentRecord fragment) {
        this.stack.push(fragment);
    }

    private final int searchStack(Fragment fragment) {
        int size = this.stack.size();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.stack, Iterable.class, "com.byted.broadcast.lite")).iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            if (l.a(fragment, ((FragmentRecord) ZeusTransformUtils.preCheckCast(it.next(), FragmentRecord.class, "com.byted.broadcast.lite")).getFragment())) {
                return size - i;
            }
            i = i2;
        }
        return -1;
    }

    public final int size() {
        return this.stack.size();
    }

    /* compiled from: CJPayFragmentManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\r\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/android/ttcjpaysdk/base/framework/manager/CJPayFragmentManager$FragmentRecord;", "", "fragment", "Landroidx/fragment/app/Fragment;", "inAnim", "", "outAnim", "(Landroid/support/v4/app/Fragment;II)V", "getFragment", "()Landroid/support/v4/app/Fragment;", "setFragment", "(Landroid/support/v4/app/Fragment;)V", "getInAnim", "()I", "getOutAnim", "setOutAnim", "(I)V", "base-framework_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class FragmentRecord {
        private Fragment fragment;
        private final int inAnim;
        private int outAnim;

        public FragmentRecord(Fragment fragment, int i, int i2) {
            this.fragment = fragment;
            this.inAnim = i;
            this.outAnim = i2;
        }

        public final Fragment getFragment() {
            return this.fragment;
        }

        public final int getInAnim() {
            return this.inAnim;
        }

        public final int getOutAnim() {
            return this.outAnim;
        }

        public final void setFragment(Fragment fragment) {
            this.fragment = fragment;
        }

        public final void setOutAnim(int i) {
            this.outAnim = i;
        }
    }
}
