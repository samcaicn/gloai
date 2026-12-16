package com.bytedance.android.livesdk.chatroom.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.jsbridge.event.RoomBannerBarEvent;
import com.bytedance.android.live.browser.jsbridge.event.RoomTopRightBannerEvent;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.chatroom.viewmodule.ActivityTopRightBannerWidget;
import com.bytedance.android.livesdk.utils.b.a;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: RoomBannerAnimationUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class u {
    private static int a = 1;
    private static int b = 1;

    public static boolean a() {
        return false;
    }

    public static void a(final View view, ActivityTopRightBannerWidget activityTopRightBannerWidget, final boolean z) {
        if (!a() || view == null || activityTopRightBannerWidget == null || activityTopRightBannerWidget.b()) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.activity_indicator_container, "id", "activity_indicator_container")), FrameLayout.class, "com.byted.broadcast.lite");
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_space2, "id", "ttlive_space2"));
        if (frameLayout == null || findViewById == null) {
            return;
        }
        UIUtils.updateLayoutMargin(frameLayout, -3, -3, 0, -3);
        UIUtils.setLayoutParams(findViewById, 0, 0);
        view.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.n.-$$Lambda$u$8T_ANCcvHIF7KmDJggk_WuibxqY
            @Override // java.lang.Runnable
            public final void run() {
                u.a(view, (TextView) null, 0, z);
            }
        });
    }

    public static void a(View view, @Nullable TextView textView, boolean z, int i) {
        TextView textView2;
        if (view == null) {
            return;
        }
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_space2, "id", "ttlive_space2"));
        if (findViewById != null) {
            UIUtils.setLayoutParams(findViewById, an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_live_room_indicator_space_right, "dimen", "ttlive_live_room_indicator_space_right")), -1);
        }
        if (textView != null && (textView2 = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.activity_indicator_banner_name_tv, "id", "activity_indicator_banner_name_tv")), TextView.class, "com.byted.broadcast.lite")) != null) {
            UIUtils.setViewVisibility(textView2, 8);
        }
        RoomTopRightBannerEvent roomTopRightBannerEvent = new RoomTopRightBannerEvent();
        roomTopRightBannerEvent.setStatus(1);
        roomTopRightBannerEvent.setAnimationTime(250L);
        if (i == 0) {
            a(view, roomTopRightBannerEvent, z);
        } else {
            if (i != 1) {
                return;
            }
            a(view, roomTopRightBannerEvent, textView, z);
        }
    }

    public static void a(final View view, ActivityTopRightBannerWidget activityTopRightBannerWidget, final TextView textView, final boolean z) {
        if (view != null) {
            if ((textView != null || a()) && activityTopRightBannerWidget != null) {
                UIUtils.setLayoutParams(view, an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_room_top_right_banner_width, "dimen", "ttlive_room_top_right_banner_width")), an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_room_top_right_banner_height, "dimen", "ttlive_room_top_right_banner_height")));
                view.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.n.-$$Lambda$u$ng6izkrjujsteewZXz4VLxRokUA
                    @Override // java.lang.Runnable
                    public final void run() {
                        u.a(view, textView, 1, z);
                    }
                });
            }
        }
    }

    public static void a(RoomTopRightBannerEvent roomTopRightBannerEvent, View view, TextView textView, boolean z) {
        a(roomTopRightBannerEvent, view, 1, textView, z);
    }

    public static void a(RoomTopRightBannerEvent roomTopRightBannerEvent, View view, boolean z) {
        a(roomTopRightBannerEvent, view, 0, (TextView) null, z);
    }

    public static void a(RoomBannerBarEvent roomBannerBarEvent, TextView textView) {
        if (roomBannerBarEvent == null) {
            return;
        }
        Logger.i("RoomBannerAnimationUtil", roomBannerBarEvent.toString());
        a(textView, roomBannerBarEvent);
    }

    private static void a(View view, final RoomTopRightBannerEvent roomTopRightBannerEvent, final boolean z) {
        if (view == null) {
            return;
        }
        final FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.task_indicator_container, "id", "task_indicator_container")), FrameLayout.class, "com.byted.broadcast.lite");
        final FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.activity_indicator_container, "id", "activity_indicator_container")), FrameLayout.class, "com.byted.broadcast.lite");
        final TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.activity_indicator_banner_name_tv, "id", "activity_indicator_banner_name_tv")), TextView.class, "com.byted.broadcast.lite");
        if (frameLayout == null || frameLayout2 == null || textView == null) {
            return;
        }
        frameLayout2.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.n.-$$Lambda$u$0y2YIfl0J6JtC6fUNskix9VFqKM
            @Override // java.lang.Runnable
            public final void run() {
                u.a(roomTopRightBannerEvent, frameLayout2, z, frameLayout, textView);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(final RoomTopRightBannerEvent roomTopRightBannerEvent, FrameLayout frameLayout, boolean z, FrameLayout frameLayout2, final TextView textView) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(roomTopRightBannerEvent.getAnimationTime());
        int a2 = a(roomTopRightBannerEvent.getStatus());
        Animator b2 = b(frameLayout, roomTopRightBannerEvent, a2, z);
        Animator b3 = b(frameLayout2, roomTopRightBannerEvent, a2, z);
        if (b3 == null || b2 == null) {
            return;
        }
        animatorSet.play(b3).with(b2);
        animatorSet.setDuration(roomTopRightBannerEvent.getAnimationTime());
        animatorSet.setInterpolator(new AccelerateInterpolator());
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.n.u.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator, boolean z2) {
                if (roomTopRightBannerEvent.getStatus() == 1) {
                    UIUtils.setViewVisibility(textView, 8);
                }
            }
        });
        animatorSet.start();
    }

    private static void a(final View view, final RoomTopRightBannerEvent roomTopRightBannerEvent, final TextView textView, final boolean z) {
        if (view == null) {
            return;
        }
        if (a.a(false)) {
            final FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.landscape_top_left_activity_banner, "id", "landscape_top_left_activity_banner")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout == null || textView == null) {
                return;
            }
            frameLayout.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.n.-$$Lambda$u$yCmz8m8KHZ8KNQP2H9qOiPu_KRE
                @Override // java.lang.Runnable
                public final void run() {
                    u.a(roomTopRightBannerEvent, frameLayout, z, textView);
                }
            });
            return;
        }
        view.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.n.-$$Lambda$u$_syVIcMVNU6efgCu4MdCH8BF3aQ
            @Override // java.lang.Runnable
            public final void run() {
                u.a(roomTopRightBannerEvent, view, z, textView);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(final RoomTopRightBannerEvent roomTopRightBannerEvent, FrameLayout frameLayout, boolean z, final TextView textView) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(roomTopRightBannerEvent.getAnimationTime());
        Animator c = c(frameLayout, roomTopRightBannerEvent, a(roomTopRightBannerEvent.getStatus()), z);
        if (c != null) {
            animatorSet.play(c);
            animatorSet.setDuration(roomTopRightBannerEvent.getAnimationTime());
            animatorSet.setInterpolator(new AccelerateInterpolator());
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.n.u.2
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator, boolean z2) {
                    if (roomTopRightBannerEvent.getStatus() == 1) {
                        UIUtils.setViewVisibility(textView, 8);
                    }
                }
            });
            animatorSet.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(final RoomTopRightBannerEvent roomTopRightBannerEvent, View view, boolean z, final TextView textView) {
        Animator a2 = a(a(view), roomTopRightBannerEvent, -a(roomTopRightBannerEvent.getStatus()), z);
        if (a2 != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(a2);
            animatorSet.setDuration(roomTopRightBannerEvent.getAnimationTime());
            animatorSet.setInterpolator(new AccelerateInterpolator());
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.n.u.3
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator, boolean z2) {
                    if (roomTopRightBannerEvent.getStatus() == 1) {
                        UIUtils.setViewVisibility(textView, 8);
                    }
                }
            });
            animatorSet.start();
        }
    }

    private static View a(View view) {
        if (ZeusTransformUtils.instanceOf(view, ViewGroup.class) && ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite")).getChildAt(0) != null) {
            View childAt = ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite")).getChildAt(0);
            if (ZeusTransformUtils.instanceOf(childAt, ViewGroup.class) && ((ViewGroup) ZeusTransformUtils.preCheckCast(childAt, ViewGroup.class, "com.byted.broadcast.lite")).getChildAt(0) != null) {
                return ((ViewGroup) ZeusTransformUtils.preCheckCast(childAt, ViewGroup.class, "com.byted.broadcast.lite")).getChildAt(0);
            }
        }
        return null;
    }

    private static Animator a(final View view, final RoomTopRightBannerEvent roomTopRightBannerEvent, int i, final boolean z) {
        if (view == null) {
            return null;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(view.getRight(), view.getRight() + i);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.chatroom.n.-$$Lambda$u$Mgv-Rf1fYR3UWTNffPNfvJjHRGA
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                u.a(view, valueAnimator);
            }
        });
        ofInt.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.n.u.4
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator, boolean z2) {
                u.b(z, roomTopRightBannerEvent.getStatus());
            }
        });
        return ofInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(View view, ValueAnimator valueAnimator) {
        view.setRight(((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, "com.byted.broadcast.lite")).intValue());
    }

    private static void a(RoomTopRightBannerEvent roomTopRightBannerEvent, View view, int i, @Nullable TextView textView, boolean z) {
        if (roomTopRightBannerEvent == null) {
            return;
        }
        Logger.i("RoomBannerAnimationUtil", roomTopRightBannerEvent.toString());
        if (i == 0) {
            a(view, roomTopRightBannerEvent, z);
        } else {
            if (i != 1) {
                return;
            }
            a(view, roomTopRightBannerEvent, textView, z);
        }
    }

    private static Animator b(View view, RoomTopRightBannerEvent roomTopRightBannerEvent, int i, final boolean z) {
        if (view == null) {
            return null;
        }
        final int status = roomTopRightBannerEvent.getStatus();
        float translationX = view.getTranslationX() + i;
        if (translationX < 0.0f) {
            return null;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationX", translationX);
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.n.u.5
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator, boolean z2) {
                u.b(z, status);
            }
        });
        return ofFloat;
    }

    private static Animator c(final View view, RoomTopRightBannerEvent roomTopRightBannerEvent, int i, final boolean z) {
        final int i2;
        if (view == null) {
            return null;
        }
        final int status = roomTopRightBannerEvent.getStatus();
        final int i3 = -i;
        if (i3 > 0) {
            i2 = an.a(21.0f);
        } else {
            i2 = view.getLayoutParams().width;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.chatroom.n.u.6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float animatedFraction = valueAnimator.getAnimatedFraction();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = (int) ((i3 * animatedFraction) + i2);
                view.setLayoutParams(layoutParams);
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.n.u.7
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator, boolean z2) {
                u.b(z, status);
            }
        });
        return ofFloat;
    }

    private static int a(int i) {
        if (i == 0) {
            return an.a(109.0f);
        }
        if (i != 1) {
            return 0;
        }
        return -an.a(109.0f);
    }

    private static void a(TextView textView, RoomBannerBarEvent roomBannerBarEvent) {
        if (roomBannerBarEvent == null || textView == null) {
            return;
        }
        textView.setText(roomBannerBarEvent.getTitle());
        textView.setTextSize(roomBannerBarEvent.getFontSize());
        String backgroundColor = roomBannerBarEvent.getBackgroundColor();
        if (!TextUtils.isEmpty(backgroundColor)) {
            textView.setBackgroundColor(Color.parseColor(backgroundColor));
        }
        String color = roomBannerBarEvent.getColor();
        if (!TextUtils.isEmpty(color)) {
            textView.setTextColor(Color.parseColor(color));
        }
        UIUtils.setViewVisibility(textView, roomBannerBarEvent.isVisible() ? 0 : 8);
    }

    public static int a(boolean z) {
        return z ? b : a;
    }

    public static boolean b(boolean z) {
        return a(z) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(boolean z, int i) {
        if (z) {
            b = i;
        } else {
            a = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(View view, @Nullable TextView textView, int i, boolean z) {
        if (a(z) != 0) {
            return;
        }
        RoomTopRightBannerEvent roomTopRightBannerEvent = new RoomTopRightBannerEvent();
        roomTopRightBannerEvent.setStatus(a(z));
        roomTopRightBannerEvent.setAnimationTime(250L);
        if (i == 0) {
            a(view, roomTopRightBannerEvent, z);
        } else {
            if (i != 1) {
                return;
            }
            a(view, roomTopRightBannerEvent, textView, z);
        }
    }
}
