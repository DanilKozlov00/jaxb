package android.arch.lifecycle;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ViewModelStore {
    private final HashMap<String, ViewModel> a = new HashMap<>();

    final void a(String str, ViewModel viewModel) {
        ViewModel viewModelPut = this.a.put(str, viewModel);
        if (viewModelPut != null) {
            viewModelPut.onCleared();
        }
    }

    final ViewModel a(String str) {
        return this.a.get(str);
    }

    public final void a() {
        Iterator<ViewModel> it = this.a.values().iterator();
        while (it.hasNext()) {
            it.next().onCleared();
        }
        this.a.clear();
    }
}
