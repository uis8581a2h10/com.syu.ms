package k0;

import android.drm.DrmManagerClient;
import android.os.SystemProperties;
import android.text.format.Time;

/* JADX INFO: loaded from: classes2.dex */
public class gs extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5786c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f5787d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 18}, new int[]{9, 18}, new int[]{10, 26}, new int[]{16, 13}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f5788e = 10;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f5789f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f5790g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f5791h = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(gs.this.f5790g);
            gs.this.f5788e = (byte) 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            gs gsVar = gs.this;
            byte b2 = (byte) (gsVar.f5788e - 1);
            gsVar.f5788e = b2;
            if (b2 <= 0) {
                l0.b0.p0(gsVar.f5790g);
                gs.this.f5788e = (byte) 5;
            } else {
                z.k.s(227, 129, 1, u0.b.f17301a0);
                if (u0.b.f17301a0 == 1) {
                    z.k.s(227, 144, 2, 127, 0);
                }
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
            z.k.s(227, -90, 6, (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN), (byte) (time.month + 1), (byte) time.monthDay, (byte) time.hour, (byte) time.minute, time.second);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        st.A(this.f5791h);
        u0.c.f17381m.a(this.f5789f, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8832i = 0;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        otVar.f8838o = 0;
        otVar.f8840q = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4 = bArr[i2] & 255;
        if (i4 == 32) {
            byte b2 = bArr[i2 + 2];
            byte b3 = bArr[i2 + 3];
            this.f5786c = b2 & 255;
            int i5 = 0;
            while (true) {
                iArr = this.f5787d;
                if (i5 >= iArr.length) {
                    break;
                }
                int i6 = this.f5786c;
                if (i6 == iArr[i5][0]) {
                    if (i6 == 0) {
                        break;
                    }
                    this.f5785b = i5;
                    break;
                }
                i5++;
            }
            int i7 = b3 & 255;
            if (i7 == 1) {
                if (i5 < iArr.length) {
                    l0.b0.l0(iArr[i5][1], 0);
                }
            } else if (i7 == 0) {
                int i8 = this.f5785b;
                if (i8 < iArr.length && i8 != 255) {
                    l0.b0.l0(iArr[i8][1], 1);
                }
                this.f5785b = 255;
            }
        } else if (i4 != 36) {
            if (i4 == 48) {
                st.i(bArr[i2 + 3], bArr[i2 + 2], false, 6400);
                return;
            }
            if (i4 == 81) {
                int i9 = i2 + 2;
                st.z0(7, (bArr[i9] >> 2) & 1);
                st.z0(8, (bArr[i9] >> 0) & 3);
                int i10 = i2 + 3;
                st.z0(9, (bArr[i10] >> 3) & 1);
                st.z0(10, (bArr[i10] >> 2) & 1);
                st.z0(11, (bArr[i10] >> 1) & 1);
                st.z0(12, (bArr[i10] >> 0) & 1);
                return;
            }
            if (i4 != 125) {
                if (i4 != 127) {
                    return;
                }
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            } else {
                if ((bArr[i2 + 2] & 255) != 1) {
                    return;
                }
                if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                    int i11 = i2 + 3;
                    l0.c0.b((bArr[i11] >> 3) & 1, (bArr[i11] >> 4) & 1, 0);
                    return;
                } else {
                    int i12 = i2 + 3;
                    l0.c0.a((bArr[i12] >> 3) & 1, (bArr[i12] >> 4) & 1, 0);
                    return;
                }
            }
        }
        byte b4 = bArr[i2 + 2];
        if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
            st.z0(2, (b4 >> 6) & 1);
            st.z0(1, (b4 >> 7) & 1);
        } else {
            st.z0(2, (b4 >> 7) & 1);
            st.z0(1, (b4 >> 6) & 1);
        }
        st.z0(4, (b4 >> 5) & 1);
        st.z0(3, (b4 >> 4) & 1);
        st.z0(0, (b4 >> 2) & 1);
        st.z0(5, (b4 >> 3) & 1);
    }

    @Override // k0.nt
    public void W2() {
        st.r0(this.f5791h);
        u0.c.f17381m.d(this.f5789f);
        l0.b0.p0(this.f5790g);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 13) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (iArr == null || iArr.length < 2) {
                return;
            }
            z.k.s(227, 144, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1 && iArr != null && iArr.length >= 2) {
            z.k.s(227, 131, 2, iArr[0], iArr[1]);
        }
    }
}
