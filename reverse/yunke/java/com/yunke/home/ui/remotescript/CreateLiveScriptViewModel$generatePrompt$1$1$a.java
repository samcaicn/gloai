package com.yunke.home.ui.remotescript;
public final class CreateLiveScriptViewModel$generatePrompt$1$1$a implements kotlinx.coroutines.flow.d {
    final synthetic com.yunke.home.ui.remotescript.CreateLiveScriptViewModel this$0;

    public CreateLiveScriptViewModel$generatePrompt$1$1$a(com.yunke.home.ui.remotescript.CreateLiveScriptViewModel p1)
    {
        this.this$0 = p1;
        return;
    }

    public final Object emit(com.yunke.home.data.b p2, kotlin.coroutines.c p3)
    {
        if (!(p2 instanceof com.yunke.home.data.b$a)) {
            if (!(p2 instanceof com.yunke.home.data.b$c)) {
                if ((p2 instanceof com.yunke.home.data.b$b)) {
                    com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.d(this.this$0).postValue(((com.yunke.home.data.b$b) p2).a());
                    com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.f(this.this$0).postValue(d4.a.a(0));
                }
            } else {
                com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.g(this.this$0).postValue(((com.yunke.home.data.b$c) p2).a());
                com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.f(this.this$0).postValue(d4.a.a(0));
                com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.e(this.this$0).postValue(d4.a.a(1));
            }
        } else {
            com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.g(this.this$0).postValue(((com.yunke.home.data.b$a) p2).a());
        }
        return kotlin.l.a;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.emit(((com.yunke.home.data.b) p1), p2);
    }
}
