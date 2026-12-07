package com.yunke.view.stickyhead.callback;
 class OnItemTouchListener$a extends android.view.GestureDetector$SimpleOnGestureListener {
    final synthetic com.yunke.view.stickyhead.callback.OnItemTouchListener a;

    private OnItemTouchListener$a(com.yunke.view.stickyhead.callback.OnItemTouchListener p1)
    {
        this.a = p1;
        return;
    }

    synthetic OnItemTouchListener$a(com.yunke.view.stickyhead.callback.OnItemTouchListener p1, com.yunke.view.stickyhead.callback.c p2)
    {
        this(p1);
        return;
    }

    public boolean onDoubleTap(android.view.MotionEvent p4)
    {
        com.yunke.view.stickyhead.callback.OnItemTouchListener.i(this.a, p4);
        try {
            if ((!com.yunke.view.stickyhead.callback.OnItemTouchListener.b(this.a)) && ((com.yunke.view.stickyhead.callback.OnItemTouchListener.e(this.a)) && ((com.yunke.view.stickyhead.callback.OnItemTouchListener.d(this.a) != null) && ((com.yunke.view.stickyhead.callback.OnItemTouchListener.a(this.a) != null) && (com.yunke.view.stickyhead.callback.OnItemTouchListener.f(this.a) <= (com.yunke.view.stickyhead.callback.OnItemTouchListener.a(this.a).getItemCount() - 1)))))) {
                com.yunke.view.stickyhead.callback.OnItemTouchListener.d(this.a).b(com.yunke.view.stickyhead.callback.OnItemTouchListener.h(this.a), com.yunke.view.stickyhead.callback.OnItemTouchListener.g(this.a), com.yunke.view.stickyhead.callback.OnItemTouchListener.f(this.a));
            }
        } catch (IndexOutOfBoundsException) {
        }
        com.yunke.view.stickyhead.callback.OnItemTouchListener.c(this.a).setIsLongpressEnabled(0);
        return com.yunke.view.stickyhead.callback.OnItemTouchListener.e(this.a);
    }

    public boolean onDown(android.view.MotionEvent p2)
    {
        com.yunke.view.stickyhead.callback.OnItemTouchListener.i(this.a, p2);
        return super.onDown(p2);
    }

    public void onLongPress(android.view.MotionEvent p4)
    {
        com.yunke.view.stickyhead.callback.OnItemTouchListener.i(this.a, p4);
        if ((!com.yunke.view.stickyhead.callback.OnItemTouchListener.b(this.a)) && ((com.yunke.view.stickyhead.callback.OnItemTouchListener.e(this.a)) && ((com.yunke.view.stickyhead.callback.OnItemTouchListener.d(this.a) != null) && ((com.yunke.view.stickyhead.callback.OnItemTouchListener.a(this.a) != null) && (com.yunke.view.stickyhead.callback.OnItemTouchListener.f(this.a) <= (com.yunke.view.stickyhead.callback.OnItemTouchListener.a(this.a).getItemCount() - 1)))))) {
            try {
                com.yunke.view.stickyhead.callback.OnItemTouchListener.d(this.a).a(com.yunke.view.stickyhead.callback.OnItemTouchListener.h(this.a), com.yunke.view.stickyhead.callback.OnItemTouchListener.g(this.a), com.yunke.view.stickyhead.callback.OnItemTouchListener.f(this.a));
                return;
            } catch (IndexOutOfBoundsException v4_11) {
                v4_11.toString();
            }
        }
        return;
    }

    public boolean onSingleTapUp(android.view.MotionEvent p4)
    {
        com.yunke.view.stickyhead.callback.OnItemTouchListener.i(this.a, p4);
        try {
            if ((!com.yunke.view.stickyhead.callback.OnItemTouchListener.b(this.a)) && ((com.yunke.view.stickyhead.callback.OnItemTouchListener.e(this.a)) && ((com.yunke.view.stickyhead.callback.OnItemTouchListener.d(this.a) != null) && ((com.yunke.view.stickyhead.callback.OnItemTouchListener.a(this.a) != null) && (com.yunke.view.stickyhead.callback.OnItemTouchListener.f(this.a) <= (com.yunke.view.stickyhead.callback.OnItemTouchListener.a(this.a).getItemCount() - 1)))))) {
                com.yunke.view.stickyhead.callback.OnItemTouchListener.d(this.a).b(com.yunke.view.stickyhead.callback.OnItemTouchListener.h(this.a), com.yunke.view.stickyhead.callback.OnItemTouchListener.g(this.a), com.yunke.view.stickyhead.callback.OnItemTouchListener.f(this.a));
            }
        } catch (IndexOutOfBoundsException) {
        }
        return com.yunke.view.stickyhead.callback.OnItemTouchListener.e(this.a);
    }
}
