package com.yunke.helper.floating;
public final class FloatingPanelOwner implements androidx.lifecycle.LifecycleOwner, androidx.lifecycle.ViewModelStoreOwner, androidx.savedstate.SavedStateRegistryOwner {
    public static final int d = 8;
    private final androidx.lifecycle.LifecycleRegistry a;
    private final androidx.lifecycle.ViewModelStore b;
    private final androidx.savedstate.SavedStateRegistryController c;

    static FloatingPanelOwner()
    {
        return;
    }

    public FloatingPanelOwner()
    {
        this.a = new androidx.lifecycle.LifecycleRegistry(this);
        this.b = new androidx.lifecycle.ViewModelStore();
        androidx.savedstate.SavedStateRegistryController v0_5 = androidx.savedstate.SavedStateRegistryController.Companion.create(this);
        v0_5.performRestore(0);
        this.c = v0_5;
        return;
    }

    public final void a()
    {
        this.b();
        if (this.getLifecycle().getCurrentState() != androidx.lifecycle.Lifecycle$State.DESTROYED) {
            this.a.handleLifecycleEvent(androidx.lifecycle.Lifecycle$Event.ON_DESTROY);
        }
        this.b.clear();
        return;
    }

    public final void b()
    {
        if (this.getLifecycle().getCurrentState().isAtLeast(androidx.lifecycle.Lifecycle$State.RESUMED)) {
            this.a.handleLifecycleEvent(androidx.lifecycle.Lifecycle$Event.ON_PAUSE);
            this.a.handleLifecycleEvent(androidx.lifecycle.Lifecycle$Event.ON_STOP);
        }
        return;
    }

    public final void c()
    {
        if (this.getLifecycle().getCurrentState() == androidx.lifecycle.Lifecycle$State.DESTROYED) {
            throw new IllegalStateException("FloatingPanelOwner 已销毁不可复用——重开必须 new 全新的 owner + ComposeView");
        } else {
            if (this.getLifecycle().getCurrentState() != androidx.lifecycle.Lifecycle$State.RESUMED) {
                if (this.getLifecycle().getCurrentState() == androidx.lifecycle.Lifecycle$State.INITIALIZED) {
                    this.a.handleLifecycleEvent(androidx.lifecycle.Lifecycle$Event.ON_CREATE);
                }
                this.a.handleLifecycleEvent(androidx.lifecycle.Lifecycle$Event.ON_START);
                this.a.handleLifecycleEvent(androidx.lifecycle.Lifecycle$Event.ON_RESUME);
                return;
            } else {
                return;
            }
        }
    }

    public androidx.lifecycle.Lifecycle getLifecycle()
    {
        return this.a;
    }

    public androidx.savedstate.SavedStateRegistry getSavedStateRegistry()
    {
        return this.c.getSavedStateRegistry();
    }

    public androidx.lifecycle.ViewModelStore getViewModelStore()
    {
        return this.b;
    }
}
