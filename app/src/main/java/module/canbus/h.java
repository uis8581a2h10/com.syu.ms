package module.canbus;

import k0.nt;
import k0.ot;
import k0.pt;
import o1.o0;

/* JADX INFO: loaded from: classes2.dex */
public class h extends nt {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f14210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f14211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f14212h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f14213i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f14214j = {0, 1, 2, 3, 4, 5, 6, 6, 7, 8, 8, 9, 10, 11, 12, 13, 14};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final o1.f<b> f14215k = new o1.f<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14216b = 100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Runnable f14217c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14218d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14219e;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (pt.a()) {
                h.d3(h.this);
                if (h.this.f14219e == 10) {
                    h.this.f14219e = 0;
                    h.this.r3();
                }
                if (h.this.f14216b > 100) {
                    h.i3(h.this);
                    if (h.this.f14218d == h.this.f14216b / 100) {
                        h.this.f14218d = 0;
                        return;
                    }
                }
                h hVar = h.this;
                if (hVar.f8513a.f8826c == 1) {
                    hVar.R2(null);
                    if (h.f14210f == h.f14212h && h.f14211g == h.f14213i) {
                        return;
                    }
                    int unused = h.f14210f = h.f14212h;
                    int unused2 = h.f14211g = h.f14213i;
                    h.this.s3();
                }
            }
        }
    }

    public static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f14222b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f14223c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f14224d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f14225e;

        public b(int i2, int i3) {
            this.f14221a = i2;
            this.f14223c = i3;
        }

        public synchronized void a(int i2, int i3) {
            this.f14224d = i2;
            this.f14225e = i3;
            if (!this.f14222b) {
                this.f14222b = true;
                o1.k.a().postDelayed(this, this.f14223c);
            }
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            z.k.s(227, 6, 7, this.f14224d, this.f14225e);
            this.f14222b = false;
        }
    }

    public static /* synthetic */ int d3(h hVar) {
        int i2 = hVar.f14219e;
        hVar.f14219e = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int i3(h hVar) {
        int i2 = hVar.f14218d;
        hVar.f14218d = i2 + 1;
        return i2;
    }

    public static void q3(int i2, int i3, int i4) {
        b bVarC = f14215k.c(i2);
        if (bVarC != null) {
            bVarC.a(i3, i4);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void N2() {
        if (pt.f9195c != 2) {
            return;
        }
        y0.f.C0 = 20;
    }

    @Override // k0.nt
    public void R2(int[] iArr) {
        if (pt.a() && this.f8513a.f8826c == 1) {
            int[] iArr2 = f14214j;
            f14212h = iArr2[o0.a(y0.f.f18056l, 0, 16)];
            f14213i = iArr2[o0.a(y0.f.f18052j, 0, 16)];
        }
    }

    @Override // k0.nt
    public void S2() {
        if (pt.f9195c != 2) {
            ot otVar = this.f8513a;
            otVar.f8824a = null;
            otVar.f8828e = 0;
            otVar.f8829f = 0;
            otVar.f8830g = 1;
            otVar.f8838o = 0;
            return;
        }
        ot otVar2 = this.f8513a;
        otVar2.f8824a = null;
        otVar2.f8828e = 0;
        otVar2.f8829f = 0;
        otVar2.f8830g = 1;
        otVar2.f8825b = 0;
        otVar2.f8826c = 1;
        otVar2.f8827d = 1;
        otVar2.f8838o = 0;
        if (pt.a()) {
            a3(0);
            init();
            l0.b0.a(this.f14217c);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        if (bArr[i2 + 1] == 8 && pt.a()) {
            l0.f0.f(bArr[i2 + 2]);
        }
    }

    @Override // k0.nt
    public void W2() {
        l0.b0.o0(this.f14217c);
        a3(0);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }

    public final void a3(int i2) {
        z.k.s(227, 5, 4, i2);
    }

    public final void init() {
        f14215k.f(1, new b(1, 100));
    }

    public final void r3() {
        s3();
    }

    public final synchronized void s3() {
        if (this.f8513a.f8826c == 0) {
            return;
        }
        q3(1, f14213i, f14212h);
    }
}
