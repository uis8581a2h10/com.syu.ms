package c1;

import android.net.dhcp.DhcpPacket;
import java.util.HashMap;
import o1.g0;
import o1.p0;
import o1.q;
import o1.x;

/* JADX INFO: loaded from: classes2.dex */
public class l extends p implements q {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f571h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f572i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f565b = new byte[1024];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f566c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f567d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f568e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f569f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f570g = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public g0 f573j = new g0(getClass().getName(), 4);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int[] f574k = new int[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public HashMap<Integer, Integer> f575l = new HashMap<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public HashMap<Integer, Integer> f576m = new HashMap<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public HashMap<Integer, Integer> f577n = new HashMap<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public HashMap<Integer, Integer> f578o = new HashMap<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public HashMap<Integer, Integer> f579p = new HashMap<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public HashMap<Integer, Integer> f580q = new HashMap<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f581r = new a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Runnable f582s = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17301a0 == 0) {
                for (int i2 = 0; i2 < l.this.f574k.length; i2++) {
                    l.this.f575l.put(Integer.valueOf(l.this.f574k[i2]), 0);
                    l.this.f576m.put(Integer.valueOf(l.this.f574k[i2]), 0);
                    l.this.f577n.put(Integer.valueOf(l.this.f574k[i2]), 0);
                    l.this.f578o.put(Integer.valueOf(l.this.f574k[i2]), 0);
                    l.this.f579p.put(Integer.valueOf(l.this.f574k[i2]), 0);
                    l.this.f580q.put(Integer.valueOf(l.this.f574k[i2]), 0);
                }
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17301a0 != 0) {
                if (l.this.f571h != 0) {
                    l.this.Z2(0);
                } else {
                    l.this.f571h = 1;
                }
                l.this.c3(85, 0, 2, 7, 255, 255, 255);
            }
        }
    }

    @Override // c1.p
    public void L2() {
        c1.b.c(this.f582s);
        this.f573j.a();
        init();
        u0.c.f17381m.a(this.f581r, 0);
    }

    @Override // c1.p, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // c1.p
    public void N2() {
        c1.b.e(this.f582s);
        this.f573j.j();
        u0.c.f17381m.d(this.f581r);
    }

    @Override // c1.p, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        switch (i2) {
            case 0:
                x.v(bVar, i2, this.f572i);
                break;
            case 1:
                for (int i4 = 0; i4 < 4; i4++) {
                    x.v(bVar, i2, i4, this.f574k[i4]);
                }
                break;
            case 2:
                for (int i5 = 0; i5 < 4; i5++) {
                    int[] iArr = this.f574k;
                    x.v(bVar, i2, iArr[i5], this.f575l.get(Integer.valueOf(iArr[i5])).intValue());
                }
                break;
            case 3:
                for (int i6 = 0; i6 < 4; i6++) {
                    int[] iArr2 = this.f574k;
                    x.v(bVar, i2, iArr2[i6], this.f576m.get(Integer.valueOf(iArr2[i6])).intValue());
                }
                break;
            case 4:
                for (int i7 = 0; i7 < 4; i7++) {
                    int[] iArr3 = this.f574k;
                    x.v(bVar, i2, iArr3[i7], this.f577n.get(Integer.valueOf(iArr3[i7])).intValue());
                }
                break;
            case 5:
                for (int i8 = 0; i8 < 4; i8++) {
                    int[] iArr4 = this.f574k;
                    x.v(bVar, i2, iArr4[i8], this.f578o.get(Integer.valueOf(iArr4[i8])).intValue());
                }
                break;
            case 6:
                for (int i9 = 0; i9 < 4; i9++) {
                    int[] iArr5 = this.f574k;
                    x.v(bVar, i2, iArr5[i9], this.f579p.get(Integer.valueOf(iArr5[i9])).intValue());
                }
                break;
            case 7:
                for (int i10 = 0; i10 < 4; i10++) {
                    int[] iArr6 = this.f574k;
                    x.v(bVar, i2, iArr6[i10], this.f580q.get(Integer.valueOf(iArr6[i10])).intValue());
                }
                break;
            case 8:
                if (a3()) {
                    x.v(bVar, i2, 1);
                } else {
                    x.v(bVar, i2, 0);
                }
                break;
        }
    }

    @Override // c1.p, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (M2(iArr, 0)) {
                this.f569f = iArr[0];
                this.f570g = false;
                return;
            }
            return;
        }
        if (i2 == 1) {
            if (M2(iArr, 0)) {
                this.f573j.g(0, this.f574k[0]);
                this.f573j.g(1, this.f574k[1]);
                this.f573j.g(2, this.f574k[2]);
                this.f573j.g(3, this.f574k[3]);
                this.f570g = true;
                return;
            }
            return;
        }
        if (i2 != 2) {
            return;
        }
        this.f573j.g(0, 0);
        this.f573j.g(1, 0);
        this.f573j.g(2, 0);
        this.f573j.g(3, 0);
        int i3 = 0;
        while (true) {
            int[] iArr2 = this.f574k;
            if (i3 >= iArr2.length) {
                this.f570g = true;
                return;
            } else {
                iArr2[i3] = 0;
                c1.b.i(1, i3, iArr2[i3]);
                i3++;
            }
        }
    }

    public final void Z2(int i2) {
        if (this.f572i != i2) {
            this.f572i = i2;
            c1.b.i(0, i2);
        }
    }

    public final boolean a3() {
        int[] iArr = this.f574k;
        if (iArr[0] != iArr[1] && iArr[0] != iArr[2] && iArr[0] != iArr[3]) {
            return true;
        }
        if (iArr[1] != iArr[0] && iArr[1] != iArr[2] && iArr[1] != iArr[3]) {
            return true;
        }
        if (iArr[2] == iArr[0] || iArr[2] == iArr[1] || iArr[2] == iArr[3]) {
            return (iArr[3] == iArr[0] || iArr[3] == iArr[1] || iArr[3] == iArr[2]) ? false : true;
        }
        return true;
    }

    @Override // o1.q
    public void b(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            a.i.a0(100L);
        } else {
            z1(bArr, 0, bArr.length);
        }
    }

    public final void b3(byte[] bArr, int i2, int i3) {
        this.f571h = 0;
        Z2(1);
        if (bArr[i2] == 0 && bArr[i2 + 1] == 2 && bArr[i2 + 2] == 7) {
            int i4 = i2 + 5;
            String.format("Ver %d.%d", Integer.valueOf((bArr[i4] >> 4) & 15), Integer.valueOf(bArr[i4] & DhcpPacket.DHCP_DOMAIN_NAME));
            return;
        }
        int iD = p0.d(bArr[i2 + 3], bArr[i2 + 4], bArr[i2 + 5]);
        if (!this.f570g) {
            int i5 = i2 + 2;
            if (((bArr[i5] >> 2) & 3) == 2 || ((bArr[i5] >> 2) & 3) == 3) {
                int[] iArr = this.f574k;
                int i6 = this.f569f;
                if (iArr[i6] != iD) {
                    iArr[i6] = iD;
                    c1.b.i(1, i6, iD);
                }
            }
        }
        int i7 = bArr[i2] & 255;
        this.f575l.put(Integer.valueOf(iD), Integer.valueOf(i7));
        c1.b.i(2, iD, i7);
        int i8 = bArr[i2 + 1] & 255;
        this.f576m.put(Integer.valueOf(iD), Integer.valueOf(i8));
        c1.b.i(3, iD, i8);
        int i9 = i2 + 2;
        int i10 = (bArr[i9] >> 6) & 3;
        this.f577n.put(Integer.valueOf(iD), Integer.valueOf(i10));
        c1.b.i(4, iD, i10);
        int i11 = (bArr[i9] >> 4) & 3;
        this.f578o.put(Integer.valueOf(iD), Integer.valueOf(i11));
        c1.b.i(5, iD, i11);
        int i12 = (bArr[i9] >> 2) & 3;
        this.f579p.put(Integer.valueOf(iD), Integer.valueOf(i12));
        c1.b.i(6, iD, i12);
        int i13 = bArr[i9] & 3;
        this.f580q.put(Integer.valueOf(iD), Integer.valueOf(i13));
        c1.b.i(7, iD, i13);
    }

    public final void c3(int... iArr) {
        int i2;
        int length = iArr.length + 1;
        byte[] bArr = new byte[length];
        int i3 = 0;
        while (true) {
            i2 = length - 1;
            if (i3 >= i2) {
                break;
            }
            bArr[i3] = (byte) iArr[i3];
            i3++;
        }
        byte b2 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            b2 = (byte) (b2 + bArr[i4]);
        }
        bArr[i2] = (byte) (-b2);
        z.a.f18151f.i(bArr);
    }

    public final void init() {
        int i2 = 0;
        this.f574k[0] = this.f573j.d(0, 0);
        this.f574k[1] = this.f573j.d(1, 0);
        this.f574k[2] = this.f573j.d(2, 0);
        this.f574k[3] = this.f573j.d(3, 0);
        while (true) {
            int[] iArr = this.f574k;
            if (i2 >= iArr.length) {
                return;
            }
            this.f575l.put(Integer.valueOf(iArr[i2]), 0);
            this.f576m.put(Integer.valueOf(this.f574k[i2]), 0);
            this.f577n.put(Integer.valueOf(this.f574k[i2]), 0);
            this.f578o.put(Integer.valueOf(this.f574k[i2]), 0);
            this.f579p.put(Integer.valueOf(this.f574k[i2]), 0);
            this.f580q.put(Integer.valueOf(this.f574k[i2]), 0);
            i2++;
        }
    }

    public void z1(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        if (this.f566c + i3 > 1024) {
            this.f566c = 0;
            this.f567d = 0;
            this.f568e = 0;
        }
        System.arraycopy(bArr, i2, this.f565b, this.f566c, i3);
        int i7 = this.f566c + i3;
        this.f566c = i7;
        int i8 = this.f568e;
        if (i8 != 0) {
            if (i8 >= i7) {
                return;
            }
            byte b2 = this.f565b[0];
            int i9 = 1;
            while (true) {
                i6 = this.f568e;
                if (i9 >= i6) {
                    break;
                }
                b2 = (byte) (b2 + this.f565b[i9]);
                i9++;
            }
            byte b3 = (byte) (-b2);
            byte[] bArr2 = this.f565b;
            if (b3 == bArr2[i6]) {
                b3(bArr2, 1, i6 - 1);
                this.f567d = this.f568e + 1;
            } else {
                this.f567d = 1;
            }
            this.f568e = 0;
        }
        int i10 = this.f566c;
        while (true) {
            i4 = this.f567d;
            if (i4 >= i10) {
                break;
            }
            byte[] bArr3 = this.f565b;
            if (bArr3[i4] == 85) {
                int i11 = i4 + 7;
                this.f568e = i11;
                if (i11 >= this.f566c) {
                    this.f568e = i11 - i4;
                    break;
                }
                byte b4 = bArr3[i4];
                while (true) {
                    i4++;
                    i5 = this.f568e;
                    if (i4 >= i5) {
                        break;
                    } else {
                        b4 = (byte) (b4 + this.f565b[i4]);
                    }
                }
                byte b5 = (byte) (-b4);
                byte[] bArr4 = this.f565b;
                if (b5 == bArr4[i5]) {
                    int i12 = this.f567d;
                    b3(bArr4, i12 + 1, (i5 - i12) - 1);
                    this.f567d = this.f568e;
                } else {
                    this.f567d++;
                }
                this.f568e = 0;
            }
            this.f567d++;
        }
        if (i4 != 0) {
            int i13 = this.f566c - i4;
            this.f566c = i13;
            if (i13 != 0) {
                byte[] bArr5 = this.f565b;
                System.arraycopy(bArr5, i4, bArr5, 0, i13);
            }
            this.f567d = 0;
        }
    }
}
