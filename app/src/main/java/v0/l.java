package v0;

import o1.q;

/* JADX INFO: loaded from: classes2.dex */
public class l extends m implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f17769a = new byte[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17770b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17771c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Runnable f17772d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f17773e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f17774f = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = u0.b.L2;
            if (i2 <= 20 && i2 >= 0) {
                l.this.f17771c = 20 - i2;
            } else if (i2 <= 40 && i2 > 20) {
                l.this.f17771c = (i2 - 20) | 128;
            }
            l.this.M2();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.M2();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17342o != 0) {
                l.this.M2();
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar = l.this;
            lVar.P2(lVar.f17769a);
        }
    }

    @Override // v0.m
    public void K2() {
        u0.c.I.a(this.f17772d, 0);
        u0.c.f17381m.a(this.f17773e, 0);
        u0.c.f17374f.a(this.f17774f, 1);
        byte[] bArr = this.f17769a;
        bArr[0] = 33;
        bArr[1] = 8;
        bArr[2] = 6;
    }

    @Override // v0.m
    public void L2() {
        u0.c.I.d(this.f17772d);
        u0.c.f17381m.d(this.f17773e);
        u0.c.f17374f.d(this.f17774f);
    }

    public void M2() {
        int i2 = u0.b.f17301a0;
        int i3 = 0;
        this.f17770b = 0;
        byte[] bArr = this.f17769a;
        bArr[3] = (byte) (i2 & 255);
        bArr[4] = 2;
        bArr[5] = 1;
        bArr[6] = (byte) this.f17771c;
        bArr[7] = 0;
        bArr[8] = 0;
        while (true) {
            byte[] bArr2 = this.f17769a;
            if (i3 >= bArr2.length - 1) {
                bArr2[9] = (byte) this.f17770b;
                P2(bArr2);
                o1.l.a().postDelayed(new d(), 2000L);
                return;
            } else {
                this.f17770b = bArr2[i3] ^ this.f17770b;
                i3++;
            }
        }
    }

    public synchronized void P2(byte[] bArr) {
        if (bArr != null) {
            z.a.f18152g.i(bArr);
        }
    }

    @Override // v0.m, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        super.Y1(bVar, i2, i3);
    }

    @Override // v0.m, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 1 && iArr != null && iArr.length > 0) {
            byte[] bArr = new byte[iArr.length];
            for (int i3 = 0; i3 < iArr.length; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
            P2(bArr);
        }
    }

    @Override // o1.q
    public void b(byte[] bArr) {
    }
}
