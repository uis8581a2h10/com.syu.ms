package z0;

import android.net.LinkCapabilities;
import android.util.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static HashMap<String, Class<? extends a>> f18284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static HashMap<Class<? extends a>, Integer> f18285c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static d f18286d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f18287a = null;

    static {
        HashMap<String, Class<? extends a>> map = new HashMap<>();
        f18284b = map;
        map.put(LinkCapabilities.Role.DEFAULT, b.class);
        f18286d = new d();
    }

    public static void f(String str, Class<? extends a> cls) {
        f18284b.put(str, cls);
    }

    public a a(String str) {
        Class<? extends a> orDefault = f18284b.getOrDefault(str, b.class);
        Log.e("Amp", ">>>>>>>>>> class " + orDefault);
        int iIntValue = f18285c.getOrDefault(orDefault, 108).intValue();
        if (orDefault != null) {
            this.f18287a = (a) new j1.a(orDefault).d(z.a.f18167v, Integer.valueOf(iIntValue)).b();
        }
        Log.e("Amp", ">>>>>>>>>> class " + orDefault + " ===>>> amp obj: " + this.f18287a + String.format(" Salve : %02X", Integer.valueOf(iIntValue)));
        return this.f18287a;
    }

    public boolean b(int i2, y.b bVar) {
        a aVar = this.f18287a;
        return aVar != null && aVar.a(i2, bVar);
    }

    public void c() {
        a aVar = this.f18287a;
        if (aVar != null) {
            aVar.b();
        }
    }

    public void d(boolean z2) {
        a aVar = this.f18287a;
        if (aVar != null) {
            aVar.c(z2);
        }
    }

    public void e() {
        a aVar = this.f18287a;
        if (aVar != null) {
            aVar.d();
        }
    }
}
