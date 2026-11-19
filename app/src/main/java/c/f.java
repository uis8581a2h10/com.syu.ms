package c;

import android.os.SystemClock;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final LinkedList<Integer> f403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static f f404h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f405a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SparseArray<List<e>> f406b = new SparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SparseArray<e> f407c = new SparseArray<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f408d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f409e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinkedList<Object> f410f = new LinkedList<>();

    static {
        LinkedList<Integer> linkedList = new LinkedList<>();
        f403g = linkedList;
        linkedList.add(25);
        linkedList.add(24);
        linkedList.add(569);
        linkedList.add(570);
        linkedList.add(4);
        linkedList.add(3);
        f404h = new f();
    }

    public f() {
        i(new c());
    }

    public static f e() {
        return f404h;
    }

    public void a(int i2, e eVar) {
        if (eVar == null) {
            return;
        }
        synchronized (this.f406b) {
            List<e> list = this.f406b.get(i2, new ArrayList());
            if (!list.contains(eVar)) {
                list.add(eVar);
            }
            this.f406b.put(i2, list);
        }
    }

    public f b() {
        this.f409e = 0L;
        return this;
    }

    public boolean c(int i2) {
        if (!m(i2)) {
            return true;
        }
        boolean zF = f(this.f406b, i2);
        if (zF) {
            return zF;
        }
        e eVar = this.f405a;
        return eVar == null ? false : eVar.e(i2);
    }

    public boolean d(int i2, int i3) {
        boolean zG = g(this.f406b, i2, i3);
        if (zG) {
            return zG;
        }
        e eVar = this.f405a;
        return eVar == null ? false : eVar.b(i2, i3);
    }

    public final boolean f(SparseArray<List<e>> sparseArray, int i2) {
        boolean zE = false;
        if (sparseArray == null) {
            return false;
        }
        synchronized (sparseArray) {
            if (sparseArray.indexOfKey(i2) < 0) {
                return false;
            }
            Iterator<e> it = sparseArray.get(i2, new ArrayList()).iterator();
            while (it.hasNext() && !(zE = it.next().e(i2))) {
            }
            return zE;
        }
    }

    public final boolean g(SparseArray<List<e>> sparseArray, int i2, int i3) {
        boolean zB = false;
        if (sparseArray == null) {
            return false;
        }
        synchronized (sparseArray) {
            if (sparseArray.indexOfKey(i2) < 0) {
                return false;
            }
            for (e eVar : sparseArray.get(i2, new ArrayList())) {
                zB = eVar.c() ? eVar.b(i2, i3) : eVar.e(i2);
                if (zB) {
                    break;
                }
            }
            return zB;
        }
    }

    public void h(int i2, e eVar) {
        if (eVar == null) {
            return;
        }
        synchronized (this.f406b) {
            List<e> list = this.f406b.get(i2, null);
            if (list == null) {
                return;
            }
            if (list.contains(eVar)) {
                list.remove(eVar);
            }
        }
    }

    public void i(e eVar) {
        this.f405a = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0012 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x0014 A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:6:0x0006, B:8:0x000c, B:13:0x0017, B:12:0x0014), top: B:17:0x0006 }] */
    public final void j(SparseArray<e> sparseArray, int i2, e eVar) {
        if (sparseArray == null) {
            return;
        }
        synchronized (sparseArray) {
            if (eVar == null) {
                try {
                    if (sparseArray.indexOfKey(i2) >= 0) {
                        sparseArray.remove(i2);
                    } else if (eVar != null) {
                        sparseArray.put(i2, eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else if (eVar != null) {
                sparseArray.put(i2, eVar);
            }
        }
    }

    public void k(int i2, e eVar) {
        a(i2, eVar);
    }

    public void l(int i2, e eVar) {
        j(this.f407c, i2, eVar);
    }

    public boolean m(int i2) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i3 = this.f408d;
        long j2 = 500;
        if (!(i2 != i3) && f403g.contains(Integer.valueOf(i3))) {
            j2 = 150;
        }
        this.f408d = i2;
        boolean z2 = jElapsedRealtime - this.f409e >= j2;
        if (z2) {
            this.f409e = jElapsedRealtime;
        }
        return z2;
    }
}
