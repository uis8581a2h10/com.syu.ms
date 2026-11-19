package o1;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<Runnable> f17011a = new ArrayList<>();

    public void a(Runnable runnable, int i2) {
        synchronized (this.f17011a) {
            try {
                if (runnable == null) {
                    return;
                }
                if (this.f17011a == null) {
                    this.f17011a = new ArrayList<>();
                }
                if (!this.f17011a.contains(runnable)) {
                    this.f17011a.add(runnable);
                }
                if (i2 == 1) {
                    runnable.run();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b() {
        synchronized (this.f17011a) {
            this.f17011a.clear();
        }
    }

    public void c() {
        synchronized (this.f17011a) {
            Iterator it = new ArrayList(this.f17011a).iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
    }

    public void d(Runnable runnable) {
        synchronized (this.f17011a) {
            try {
                if (runnable == null) {
                    return;
                }
                ArrayList<Runnable> arrayList = this.f17011a;
                if (arrayList != null) {
                    arrayList.remove(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
