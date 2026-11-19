package b;

import android.net.ProxyProperties;
import android.os.SystemClock;
import android.util.Base64;
import java.util.ArrayList;
import java.util.List;
import o1.s0;

/* JADX INFO: loaded from: classes.dex */
public class a implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static a f245i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<String> f249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f250e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f251f = -2147483648L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f252g = new RunnableC0009a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f253h = new b();

    /* JADX INFO: renamed from: b.a$a, reason: collision with other inner class name */
    public class RunnableC0009a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f254a = -1;

        public RunnableC0009a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z2;
            int i2 = this.f254a;
            int i3 = u0.b.f17301a0;
            if (i2 != i3) {
                a aVar = a.this;
                aVar.f246a = aVar.f247b;
                z2 = true;
            } else {
                z2 = false;
            }
            if (i3 == 0) {
                a aVar2 = a.this;
                if (aVar2.f251f != -2147483648L) {
                    aVar2.f251f = 0L;
                }
                aVar2.f250e = null;
            }
            this.f254a = i3;
            a aVar3 = a.this;
            boolean z3 = aVar3.f246a;
            if (z3) {
                u0.d.I3(129, aVar3.c(z3));
            }
            if (z2) {
                if (this.f254a == 1) {
                    h0.d.f2531i.a(a.this, 1);
                } else {
                    h0.d.f2531i.d(a.this);
                }
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int iC;
            if (u0.b.f17342o == 1) {
                iC = 0;
            } else {
                a aVar = a.this;
                iC = aVar.c(aVar.f246a);
            }
            u0.d.I3(129, iC);
        }
    }

    public a() {
        this.f246a = true;
        this.f247b = true;
        this.f249d = null;
        this.f247b = m1.c.c(205, 0) == 1;
        this.f249d = s0.u(m1.c.d(202, ProxyProperties.LOCAL_EXCL_LIST));
        String strD = m1.c.d(203, ProxyProperties.LOCAL_EXCL_LIST);
        this.f246a = this.f246a && this.f247b;
        if (s0.t(strD)) {
            this.f248c = "0123";
        } else {
            this.f248c = b(strD);
        }
        u0.c.f17381m.a(this.f252g, 1);
        u0.c.f17374f.a(this.f253h, 0);
    }

    public static a e() {
        if (f245i == null) {
            f245i = new a();
        }
        return f245i;
    }

    public void a(String str) {
        if (this.f249d.contains(str)) {
            return;
        }
        this.f249d.add(str);
        m1.c.f(202, s0.v(this.f249d).toString());
        p();
    }

    public String b(String str) {
        return new String(Base64.decode(str, 0));
    }

    public int c(boolean z2) {
        int i2 = (u0.b.f17321h == 0 && this.f247b && z2) ? 1 : 0;
        this.f246a = i2 == 1;
        return i2;
    }

    public void d() {
        this.f249d.clear();
        this.f250e = null;
        u0.d.K3(128, ProxyProperties.LOCAL_EXCL_LIST);
    }

    public List<String> f() {
        return this.f249d;
    }

    public String g() {
        return this.f248c;
    }

    public boolean h() {
        return this.f247b;
    }

    public boolean i() {
        return this.f246a;
    }

    public void j(int i2) {
        if (this.f246a || !this.f247b) {
            return;
        }
        u0.d.I3(129, c(true));
        this.f250e = null;
        if (i2 != 0) {
            this.f251f = SystemClock.elapsedRealtime();
        } else {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f251f = jElapsedRealtime < 300000 ? jElapsedRealtime - 300000 : 0L;
        }
    }

    public void k(String str) {
        if (this.f249d.contains(str)) {
            if (s0.j(this.f250e, str)) {
                this.f250e = null;
            }
            this.f249d.remove(str);
            m1.c.f(202, s0.v(this.f249d).toString());
            p();
        }
    }

    public void l(boolean z2) {
        if (this.f247b != z2) {
            this.f247b = z2;
            m1.c.e(205, z2 ? 1 : 0);
            u0.d.I3(129, c(this.f246a));
        }
    }

    public void m(String str) {
        if (str == null || str.equals(this.f248c)) {
            return;
        }
        this.f248c = str;
        m1.c.f(203, n(str));
        u0.d.K3(127, this.f248c);
    }

    public String n(String str) {
        return new String(Base64.encodeToString(str.getBytes(), 0));
    }

    public void o(String str) {
        if (this.f246a && str != null && str.equals(this.f248c)) {
            this.f246a = false;
        }
        u0.d.I3(129, c(this.f246a));
    }

    public void p() {
        ArrayList arrayList = this.f249d == null ? new ArrayList() : new ArrayList(this.f249d);
        int size = arrayList.size();
        String[] strArr = null;
        if (size > 0) {
            strArr = new String[size];
            arrayList.toArray(strArr);
        }
        u0.d.K3(128, strArr);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (SystemClock.elapsedRealtime() - this.f251f >= 300000 && this.f246a && this.f249d.contains(h0.c.f2512p)) {
            this.f246a = false;
            this.f251f = 0L;
            this.f250e = h0.c.f2512p;
            u0.d.I3(129, c(false));
            return;
        }
        if (s0.t(this.f250e) || !s0.t(h0.c.f2512p)) {
            return;
        }
        this.f250e = null;
        if (h1.a.d().e() != 1) {
            j(0);
        }
    }
}
