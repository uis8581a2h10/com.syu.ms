package k0;

import android.net.ProxyProperties;

/* JADX INFO: loaded from: classes2.dex */
public class na extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Runnable f8288b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Runnable f8289c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Runnable f8290d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f8291e = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f8292f = new e();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.i();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.D0();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            na.this.b3((byte) 1, u0.b.l3);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            na.this.b3((byte) 2, u0.b.n3);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            na.this.b3((byte) 3, u0.b.m3);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        u0.c.f17383o.a(this.f8290d, 1);
        u0.c.f17384p.a(this.f8292f, 1);
        u0.c.f17385q.a(this.f8291e, 1);
        y0.g.f18089d.a(this.f8289c, 1);
        y0.g.f18090e.a(this.f8289c, 1);
        w0.e.f17810a.a(this.f8288b, 1);
        u0.c.f17369a.a(this.f8288b, 1);
        u0.c.f17387s.a(this.f8288b, 1);
        u0.c.f17388t.a(this.f8288b, 1);
        l0.b0.b(this.f8288b);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
        y0.g.f18089d.d(this.f8289c);
        y0.g.f18090e.d(this.f8289c);
        w0.e.f17810a.d(this.f8288b);
        u0.c.f17369a.d(this.f8288b);
        u0.c.f17387s.d(this.f8288b);
        u0.c.f17388t.d(this.f8288b);
        l0.b0.p0(this.f8288b);
        u0.c.f17383o.d(this.f8290d);
        u0.c.f17384p.d(this.f8292f);
        u0.c.f17385q.d(this.f8291e);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }

    public final void b3(byte b2, String str) {
        if (str == null) {
            str = ProxyProperties.LOCAL_EXCL_LIST;
        }
        int length = str.length() <= 21 ? str.length() : 21;
        int i2 = length * 2;
        int[] iArr = new int[i2 + 4 + 1];
        iArr[0] = -29;
        iArr[1] = -63;
        iArr[2] = (byte) (i2 + 2);
        iArr[3] = 1;
        iArr[4] = b2;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = i3 << 1;
            iArr[i4 + 5] = (byte) ((str.charAt(i3) >> '\b') & 255);
            iArr[i4 + 6] = (byte) (str.charAt(i3) & 255);
        }
        z.k.s(iArr);
    }
}
