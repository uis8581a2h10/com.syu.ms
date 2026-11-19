package k0;

import android.os.SystemProperties;
import android.text.format.Time;

/* JADX INFO: loaded from: classes2.dex */
public class fb extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5180e = 255;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[][] f5181f = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{4, 13}, new int[]{5, 18}, new int[]{6, 26}, new int[]{8, 3}, new int[]{9, 4}, new int[]{10, 2}, new int[]{11, 2}, new int[]{24, 1}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f5182g = {new int[]{1, 0}, new int[]{2, 3}, new int[]{3, 4}, new int[]{6, 6}, new int[]{9, 12}, new int[]{31, 53}, new int[]{32, 1}, new int[]{43, 5}, new int[]{44, 2}, new int[]{45, 54}, new int[]{47, 5}, new int[]{55, 55}, new int[]{69, 7}, new int[]{70, 8}};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5183h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5184i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5185j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f5186k = new a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f5187l = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f5188m = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            fb fbVar = fb.this;
            fbVar.f5183h = 0;
            fbVar.f5184i = 0;
            l0.b0.b(fbVar.f5187l);
            fb.this.f5185j = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            fb fbVar = fb.this;
            int i2 = fbVar.f5185j - 1;
            fbVar.f5185j = i2;
            if (i2 > 0) {
                z.k.s(227, 2, 36, 26, 13);
            } else {
                l0.b0.p0(fbVar.f5187l);
                fb.this.f5185j = 5;
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 3, -75, (byte) time.hour, (byte) time.minute, (byte) time.second);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        st.A(this.f5188m);
        st.A(l0.h0.f13102d);
        w0.e.f17810a.a(l0.h0.f13102d, 1);
        w0.e.f17814e.a(l0.h0.f13102d, 1);
        u0.c.f17381m.a(this.f5186k, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8838o = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int[][] iArr2;
        int i4;
        byte b2 = bArr[i2 + 1];
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 26) {
            if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                int i5 = i2 + 4;
                l0.c0.b((bArr[i5] >> 1) & 1, (bArr[i5] >> 0) & 1, (bArr[i5] >> 2) & 1);
                return;
            } else {
                int i6 = i2 + 4;
                l0.c0.a((bArr[i6] >> 1) & 1, (bArr[i6] >> 0) & 1, (bArr[i6] >> 2) & 1);
                return;
            }
        }
        if (b2 == 17) {
            byte b3 = bArr[i2 + 2];
            if (pt.a()) {
                byte b4 = bArr[i2 + 4];
                byte b5 = bArr[i2 + 5];
                this.f5178c = b4 & 255;
                int i7 = 0;
                while (true) {
                    iArr = this.f5181f;
                    if (i7 >= iArr.length) {
                        break;
                    }
                    int i8 = this.f5178c;
                    if (i8 == iArr[i7][0]) {
                        if (i8 == 0) {
                            break;
                        }
                        this.f5177b = i7;
                        break;
                    }
                    i7++;
                }
                if ((b5 & 255) == 0) {
                    int i9 = this.f5177b;
                    if (i9 < iArr.length && i9 != 255) {
                        l0.b0.l0(iArr[i9][1], 1);
                    }
                    this.f5177b = 255;
                } else if (i7 < iArr.length) {
                    l0.b0.l0(iArr[i7][1], 0);
                }
                st.i(bArr[i2 + 9] & 255, bArr[i2 + 8] & 255, true, 540);
                return;
            }
            return;
        }
        if (b2 == 18) {
            byte b6 = bArr[i2 + 4];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b6 >> 6) & 1);
                st.z0(2, (b6 >> 7) & 1);
            } else {
                st.z0(1, (b6 >> 7) & 1);
                st.z0(2, (b6 >> 6) & 1);
            }
            st.z0(3, (b6 >> 5) & 1);
            st.z0(4, (b6 >> 4) & 1);
            st.z0(5, (b6 >> 3) & 1);
            return;
        }
        if (b2 == 33) {
            if (pt.a()) {
                this.f5179d = bArr[i2 + 2] & 255;
                byte b7 = bArr[i2 + 3];
                int i10 = 0;
                while (true) {
                    iArr2 = this.f5182g;
                    if (i10 >= iArr2.length) {
                        break;
                    }
                    int i11 = this.f5179d;
                    if (i11 == iArr2[i10][0]) {
                        if (i11 == 0) {
                            break;
                        }
                        this.f5180e = i10;
                        break;
                    }
                    i10++;
                }
                if ((b7 & 255) != 0) {
                    if (i10 < iArr2.length) {
                        l0.b0.l0(iArr2[i10][1], 0);
                        return;
                    }
                    return;
                } else {
                    int i12 = this.f5180e;
                    if (i12 < iArr2.length && i12 != 255) {
                        l0.b0.l0(iArr2[i12][1], 1);
                    }
                    this.f5180e = 255;
                    return;
                }
            }
            return;
        }
        if (b2 == 34 && pt.a()) {
            byte b8 = bArr[i2 + 2];
            byte b9 = bArr[i2 + 3];
            if (b8 != 1) {
                if (b8 == 2 && b9 != (i4 = this.f5184i)) {
                    if (b9 > i4) {
                        for (int i13 = 0; i13 < b9 - this.f5184i; i13++) {
                            l0.b0.l0(31, 0);
                        }
                        l0.b0.l0(31, 1);
                    } else if (b9 < i4) {
                        for (int i14 = 0; i14 < this.f5184i - b9; i14++) {
                            l0.b0.l0(30, 0);
                        }
                        l0.b0.l0(30, 1);
                    }
                    this.f5184i = b9;
                    return;
                }
                return;
            }
            int i15 = this.f5183h;
            if (b9 != i15) {
                if (b9 > i15) {
                    for (int i16 = 0; i16 < b9 - this.f5183h; i16++) {
                        l0.b0.l0(7, 0);
                    }
                    l0.b0.l0(7, 1);
                } else if (b9 < i15) {
                    for (int i17 = 0; i17 < this.f5183h - b9; i17++) {
                        l0.b0.l0(8, 0);
                    }
                    l0.b0.l0(8, 1);
                }
                this.f5183h = b9;
            }
        }
    }

    @Override // k0.nt
    public void W2() {
        st.r0(this.f5188m);
        st.r0(l0.h0.f13102d);
        w0.e.f17810a.d(l0.h0.f13102d);
        w0.e.f17814e.d(l0.h0.f13102d);
        u0.c.f17381m.d(this.f5186k);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 6) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
