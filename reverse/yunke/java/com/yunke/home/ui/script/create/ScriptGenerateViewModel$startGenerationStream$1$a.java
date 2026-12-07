package com.yunke.home.ui.script.create;
public final class ScriptGenerateViewModel$startGenerationStream$1$a implements kotlinx.coroutines.flow.d {
    final synthetic com.yunke.home.ui.script.create.ScriptGenerateViewModel this$0;

    public ScriptGenerateViewModel$startGenerationStream$1$a(com.yunke.home.ui.script.create.ScriptGenerateViewModel p1)
    {
        this.this$0 = p1;
        return;
    }

    public final Object emit(com.yunke.home.data.b p3, kotlin.coroutines.c p4)
    {
        if (!(p3 instanceof com.yunke.home.data.b$a)) {
            if (!(p3 instanceof com.yunke.home.data.b$c)) {
                if ((p3 instanceof com.yunke.home.data.b$b)) {
                    com.yunke.home.ui.script.create.ScriptGenerateViewModel.b(this.this$0).setValue(((com.yunke.home.data.b$b) p3).a());
                    com.yunke.home.ui.script.create.ScriptGenerateViewModel.d(this.this$0).setValue(d4.a.a(0));
                    com.yunke.home.ui.script.create.ScriptGenerateViewModel.e(this.this$0, 0);
                }
            } else {
                com.yunke.home.ui.script.create.ScriptGenerateViewModel.c(this.this$0).setValue(((com.yunke.home.data.b$c) p3).a());
                com.yunke.home.ui.script.create.ScriptGenerateViewModel.d(this.this$0).setValue(d4.a.a(0));
                com.yunke.home.ui.script.create.ScriptGenerateViewModel.e(this.this$0, 0);
            }
        } else {
            com.yunke.home.ui.script.create.ScriptGenerateViewModel.c(this.this$0).setValue(((com.yunke.home.data.b$a) p3).a());
        }
        return kotlin.l.a;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.emit(((com.yunke.home.data.b) p1), p2);
    }
}
