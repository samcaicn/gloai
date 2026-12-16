package com.android.ttcjpaysdk.integrated.counter;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.android.ttcjpaysdk.base.imageloader.ImageLoader;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayIntegratedAdBannerCarouselView extends FrameLayout {
    private static final int FIRST_PAGE = 1;
    private static final int mAutoPlayTime = 2000;
    private int currentPosition;
    private float downX;
    private float downY;
    private boolean isAutoPlay;
    private List<Integer> mAutoPlayTimes;
    private Handler mHandler;
    private volatile boolean mIsMoveEvent;
    private LinearLayout mLayoutDots;
    private OnItemBannerClick mListener;
    private LinkedList<String> mNetImage;
    private OnItemShow mOnItemShowListener;
    private int mRealBannerCount;
    private ViewPager mViewPager;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnItemBannerClick {
        void onItemClick(int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnItemShow {
        void onItemShow(int i);
    }

    static /* synthetic */ int access$208(CJPayIntegratedAdBannerCarouselView cJPayIntegratedAdBannerCarouselView) {
        int i = cJPayIntegratedAdBannerCarouselView.currentPosition;
        cJPayIntegratedAdBannerCarouselView.currentPosition = i + 1;
        return i;
    }

    public CJPayIntegratedAdBannerCarouselView(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        this.currentPosition = 1;
        this.mHandler = new Handler();
        this.isAutoPlay = true;
        intViews();
    }

    public CJPayIntegratedAdBannerCarouselView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.currentPosition = 1;
        this.mHandler = new Handler();
        this.isAutoPlay = true;
        intViews();
    }

    public CJPayIntegratedAdBannerCarouselView(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i);
        this.currentPosition = 1;
        this.mHandler = new Handler();
        this.isAutoPlay = true;
        intViews();
    }

    public CJPayIntegratedAdBannerCarouselView(Context context, AttributeSet attributeSet, int i, int i2) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i, i2);
        this.currentPosition = 1;
        this.mHandler = new Handler();
        this.isAutoPlay = true;
        intViews();
    }

    private void intViews() {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.cj_pay_view_integrated_ad_banner_carousel_layout, "layout", "cj_pay_view_integrated_ad_banner_carousel_layout"), this, true, "com.byted.broadcast.lite");
        this.mViewPager = (ViewPager) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_ad_banner_pager, "id", "cj_pay_ad_banner_pager")), ViewPager.class, "com.byted.broadcast.lite");
        this.mLayoutDots = (LinearLayout) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_ad_banner_dots, "id", "cj_pay_ad_banner_dots")), LinearLayout.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setNetImage(List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null || list2.size() == 0) {
            return;
        }
        this.mRealBannerCount = list2.size();
        LinkedList<String> linkedList = new LinkedList<>();
        this.mNetImage = linkedList;
        int i = this.mRealBannerCount;
        if (i == 1) {
            linkedList.addAll(list2);
            initViewPager();
        } else if (i >= 2) {
            linkedList.addAll(list2);
            this.mNetImage.addFirst(list2.get(list2.size() - 1));
            this.mNetImage.addLast(list2.get(0));
            createDots();
            initViewPager();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onItemShow(int i) {
        OnItemShow onItemShow = this.mOnItemShowListener;
        if (onItemShow != null) {
            onItemShow.onItemShow(i);
        }
    }

    private void initViewPager() {
        this.mViewPager.setAdapter(new BannerAdapter());
        if (this.mRealBannerCount == 1) {
            this.mViewPager.setCurrentItem(0);
        } else {
            this.mViewPager.setCurrentItem(1);
        }
        onItemShow(1);
        this.mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.android.ttcjpaysdk.integrated.counter.CJPayIntegratedAdBannerCarouselView.1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
                if (f == 0.0f || i2 == 0) {
                    return;
                }
                CJPayIntegratedAdBannerCarouselView.this.stopAutoPlay();
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                if (CJPayIntegratedAdBannerCarouselView.this.mRealBannerCount == 1) {
                    CJPayIntegratedAdBannerCarouselView.this.currentPosition = 1;
                } else if (CJPayIntegratedAdBannerCarouselView.this.mRealBannerCount >= 2) {
                    if (i == CJPayIntegratedAdBannerCarouselView.this.mNetImage.size() - 1) {
                        CJPayIntegratedAdBannerCarouselView.this.currentPosition = 1;
                    } else if (i != 0) {
                        CJPayIntegratedAdBannerCarouselView.this.currentPosition = i;
                    } else {
                        CJPayIntegratedAdBannerCarouselView cJPayIntegratedAdBannerCarouselView = CJPayIntegratedAdBannerCarouselView.this;
                        cJPayIntegratedAdBannerCarouselView.currentPosition = cJPayIntegratedAdBannerCarouselView.mRealBannerCount;
                    }
                    CJPayIntegratedAdBannerCarouselView cJPayIntegratedAdBannerCarouselView2 = CJPayIntegratedAdBannerCarouselView.this;
                    cJPayIntegratedAdBannerCarouselView2.updateDot(cJPayIntegratedAdBannerCarouselView2.currentPosition - 1);
                }
                CJPayIntegratedAdBannerCarouselView.this.onItemShow(i);
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
                if (i == 0) {
                    CJPayIntegratedAdBannerCarouselView.this.mViewPager.setCurrentItem(CJPayIntegratedAdBannerCarouselView.this.currentPosition, false);
                    if (CJPayIntegratedAdBannerCarouselView.this.mRealBannerCount <= 1 || !CJPayIntegratedAdBannerCarouselView.this.isAutoPlay) {
                        return;
                    }
                    CJPayIntegratedAdBannerCarouselView.this.startAutoPlay();
                }
            }
        });
    }

    private void createDots() {
        int i = this.mRealBannerCount;
        if (i <= 1) {
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            ImageView imageView = new ImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            if (i2 == 0) {
                imageView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_ad_banner_point_select, "drawable", "cj_pay_icon_ad_banner_point_select"));
            } else {
                imageView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_ad_banner_point_normal, "drawable", "cj_pay_icon_ad_banner_point_normal"));
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 5.0f), 0, CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 5.0f), 0);
            this.mLayoutDots.addView(imageView, layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDot(int i) {
        if (i < 0 || i >= this.mRealBannerCount) {
            return;
        }
        int childCount = this.mLayoutDots.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(this.mLayoutDots.getChildAt(i2), ImageView.class, "com.byted.broadcast.lite");
            if (i == i2) {
                imageView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_ad_banner_point_select, "drawable", "cj_pay_icon_ad_banner_point_select"));
            } else {
                imageView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_ad_banner_point_normal, "drawable", "cj_pay_icon_ad_banner_point_normal"));
            }
        }
    }

    public void start() {
        stop();
        this.isAutoPlay = true;
        if (this.mRealBannerCount > 1) {
            startAutoPlay();
        }
    }

    public void stop() {
        this.isAutoPlay = false;
        stopAutoPlay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startAutoPlay() {
        stopAutoPlay();
        this.mHandler.postDelayed(new Runnable() { // from class: com.android.ttcjpaysdk.integrated.counter.CJPayIntegratedAdBannerCarouselView.2
            @Override // java.lang.Runnable
            public void run() {
                if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CJPayIntegratedAdBannerCarouselView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || ((Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CJPayIntegratedAdBannerCarouselView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).isFinishing()) {
                    return;
                }
                CJPayIntegratedAdBannerCarouselView.access$208(CJPayIntegratedAdBannerCarouselView.this);
                CJPayIntegratedAdBannerCarouselView.this.mViewPager.setCurrentItem(CJPayIntegratedAdBannerCarouselView.this.currentPosition);
            }
        }, getCurrentAutoPlayTime());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopAutoPlay() {
        this.mHandler.removeCallbacksAndMessages(null);
    }

    public void setAutoPlay(boolean z) {
        this.isAutoPlay = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        OnItemBannerClick onItemBannerClick;
        if (this.isAutoPlay) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.downX = motionEvent.getRawX();
                this.downY = motionEvent.getRawY();
                getParent().requestDisallowInterceptTouchEvent(true);
            } else if (action == 1) {
                this.downX = 0.0f;
                this.downY = 0.0f;
                if (!this.mIsMoveEvent && (onItemBannerClick = this.mListener) != null) {
                    onItemBannerClick.onItemClick(this.currentPosition);
                }
                this.mIsMoveEvent = false;
            } else if (action == 2 && (Math.abs(motionEvent.getRawX() - this.downX) > 100.0f || Math.abs(motionEvent.getRawY() - this.downY) > 100.0f)) {
                this.mIsMoveEvent = true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class BannerAdapter extends PagerAdapter {
        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        public BannerAdapter() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return CJPayIntegratedAdBannerCarouselView.this.mNetImage.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            ImageView imageView = new ImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CJPayIntegratedAdBannerCarouselView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            CJPayIntegratedAdBannerCarouselView cJPayIntegratedAdBannerCarouselView = CJPayIntegratedAdBannerCarouselView.this;
            cJPayIntegratedAdBannerCarouselView.loadImage((String) ZeusTransformUtils.preCheckCast(cJPayIntegratedAdBannerCarouselView.mNetImage.get(i), String.class, "com.byted.broadcast.lite"), imageView);
            viewGroup.addView(imageView);
            return imageView;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadImage(final String str, final ImageView imageView) {
        imageView.setTag(str);
        ImageLoader.INSTANCE.getInstance().loadImage(str, new ImageLoader.OnImageLoaderListener() { // from class: com.android.ttcjpaysdk.integrated.counter.CJPayIntegratedAdBannerCarouselView.3
            @Override // com.android.ttcjpaysdk.base.imageloader.ImageLoader.OnImageLoaderListener
            public void loadFinished(Bitmap bitmap) {
                if (str.equals(imageView.getTag())) {
                    imageView.setImageBitmap(bitmap);
                }
            }
        });
    }

    public void setOnItemClickListener(OnItemBannerClick onItemBannerClick) {
        this.mListener = (OnItemBannerClick) ZeusTransformUtils.wrapperContextForParams(onItemBannerClick, OnItemBannerClick.class, "com.byted.broadcast.lite");
    }

    public void setOnItemShowListener(OnItemShow onItemShow) {
        this.mOnItemShowListener = (OnItemShow) ZeusTransformUtils.wrapperContextForParams(onItemShow, OnItemShow.class, "com.byted.broadcast.lite");
    }

    public void setAutoPlayTimes(List<Integer> list) {
        this.mAutoPlayTimes = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public int getCurrentAutoPlayTime() {
        List<Integer> list = this.mAutoPlayTimes;
        if (list == null) {
            return mAutoPlayTime;
        }
        int i = this.currentPosition;
        return (i + (-1) < 0 || i + (-1) >= list.size()) ? mAutoPlayTime : ((Integer) ZeusTransformUtils.preCheckCast(this.mAutoPlayTimes.get(this.currentPosition - 1), Integer.class, "com.byted.broadcast.lite")).intValue();
    }
}
