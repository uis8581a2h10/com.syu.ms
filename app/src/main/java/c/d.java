package c;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import o1.j;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static d f380j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile ConcurrentHashMap<String, Integer> f385e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Handler f389i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray<b> f381a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray<CopyOnWriteArrayList<a>> f382b = new SparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseBooleanArray f383c = new SparseBooleanArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f384d = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap<String, ConcurrentHashMap<String, Boolean>> f386f = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ConcurrentHashMap<String, String> f387g = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ConcurrentHashMap<String, Integer> f388h = new ConcurrentHashMap<>();

    public interface a {
        boolean a(int i2);

        boolean b(int i2);
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f390a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f392c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Runnable f393d = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f391b = SystemClock.elapsedRealtime();

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (d.this.f381a) {
                    if (d.this.f381a.indexOfKey(b.this.f390a) < 0) {
                        return;
                    }
                    b bVar = b.this;
                    bVar.f392c = true;
                    d.this.j(bVar.f390a);
                    if (d.this.f383c.get(b.this.f390a, false)) {
                        j.b(d.this.f389i, this, 150L);
                    }
                }
            }
        }

        public b(int i2) {
            this.f390a = i2;
        }
    }

    public d() {
        this.f385e = null;
        this.f385e = new ConcurrentHashMap<>();
        HandlerThread handlerThread = new HandlerThread("MS-InputDispatcher");
        handlerThread.start();
        this.f389i = new Handler(handlerThread.getLooper());
    }

    public static synchronized d k() {
        if (f380j == null) {
            f380j = new d();
        }
        return f380j;
    }

    public void e(a aVar, boolean z2, int... iArr) {
        if (aVar == null) {
            return;
        }
        synchronized (this.f382b) {
            for (int i2 : iArr) {
                CopyOnWriteArrayList<a> copyOnWriteArrayList = this.f382b.get(i2);
                if (copyOnWriteArrayList == null) {
                    copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                    this.f382b.put(i2, copyOnWriteArrayList);
                }
                if (!copyOnWriteArrayList.contains(aVar)) {
                    copyOnWriteArrayList.clear();
                    copyOnWriteArrayList.add(aVar);
                }
                if (z2) {
                    this.f383c.put(i2, true);
                }
            }
        }
    }

    public void f(a aVar, int... iArr) {
        e(aVar, false, iArr);
    }

    public void g(int i2, int i3) {
        b bVar;
        if (i3 == 0) {
            synchronized (this.f381a) {
                if (this.f381a.indexOfKey(i2) >= 0) {
                    return;
                }
                b bVar2 = new b(i2);
                this.f381a.put(i2, bVar2);
                j.b(this.f389i, bVar2.f393d, 500L);
                return;
            }
        }
        if (i3 == 1) {
            synchronized (this.f381a) {
                bVar = this.f381a.get(i2);
                this.f381a.delete(i2);
            }
            if (bVar == null) {
                return;
            }
            j.e(this.f389i, bVar.f393d);
            if (bVar.f392c) {
                return;
            }
            i(i2);
        }
    }

    public boolean h(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        if (this.f386f.containsKey(str)) {
            Integer numRemove = this.f388h.remove(str);
            if (numRemove != null && numRemove.intValue() >= 0) {
                g(numRemove.intValue(), 1);
            }
            return true;
        }
        int iP = p(str);
        if (iP == 0) {
            return false;
        }
        String str2 = this.f387g.get(str);
        if (str2 != null) {
            this.f388h.put(str2, Integer.valueOf(iP));
        }
        g(iP, 0);
        return true;
    }

    public final void i(int i2) {
        CopyOnWriteArrayList<a> copyOnWriteArrayList = this.f382b.get(i2);
        if (copyOnWriteArrayList == null) {
            return;
        }
        boolean z2 = false;
        Iterator<a> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            if (it.next().b(i2)) {
                z2 = true;
            }
            if (z2) {
                return;
            }
        }
        n(i2);
    }

    public final void j(int i2) {
        CopyOnWriteArrayList<a> copyOnWriteArrayList = this.f382b.get(i2);
        if (copyOnWriteArrayList == null) {
            return;
        }
        boolean z2 = false;
        Iterator<a> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            if (it.next().a(i2)) {
                z2 = true;
            }
            if (z2) {
                return;
            }
        }
        o(i2);
    }

    public void l(String str, int i2) {
        if (str == null || str.isEmpty()) {
            return;
        }
        synchronized (this.f384d) {
            this.f385e.put(str, Integer.valueOf(i2));
        }
    }

    public void m(String str, String... strArr) {
        if (str == null || str.isEmpty()) {
            return;
        }
        ConcurrentHashMap<String, Boolean> concurrentHashMap = new ConcurrentHashMap<>();
        if (strArr != null) {
            for (String str2 : strArr) {
                if (str2 != null && !str2.isEmpty()) {
                    concurrentHashMap.put(str2, Boolean.TRUE);
                    this.f387g.put(str2, str);
                }
            }
        }
        this.f386f.put(str, concurrentHashMap);
    }

    public boolean n(int i2) {
        f.e().c(i2);
        return true;
    }

    public boolean o(int i2) {
        f.e().c(i2);
        return true;
    }

    public final int p(String str) {
        Integer num;
        if (str == null || str.isEmpty() || (num = this.f385e.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }
}
