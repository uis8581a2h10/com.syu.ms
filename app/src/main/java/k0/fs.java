package k0;

import android.drm.DrmManagerClient;
import android.os.SystemProperties;
import android.text.format.Time;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class fs extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Runnable f5465b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5466c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Runnable f5467d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f5468e = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 118, 7, time.year + DrmManagerClient.ERROR_UNKNOWN, time.month, time.monthDay + 1, time.hour, time.minute, time.second, 0);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(fs.this.f5468e);
            fs.this.f5466c = 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            fs fsVar = fs.this;
            int i2 = fsVar.f5466c - 1;
            fsVar.f5466c = i2;
            if (i2 <= 0) {
                l0.b0.p0(fsVar.f5468e);
                fs.this.f5466c = 5;
            } else {
                z.k.s(227, 129, 1, u0.b.f17301a0);
                if (u0.b.f17301a0 == 1) {
                    z.k.s(227, 144, 1, 48);
                }
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void O2(int[] iArr) {
        if (iArr == null || iArr.length < 2) {
            return;
        }
        int i2 = iArr[0];
        a.f.p().t(LogType.CANBUS, "Air codeCmd = " + iArr[0] + "      value = " + iArr[1]);
        if (i2 == 33) {
            if (iArr[1] != 0) {
                if (pt.f9203g[10] == 0) {
                    a3(1);
                    return;
                }
                return;
            } else {
                if (pt.f9203g[10] == 1) {
                    a3(1);
                    return;
                }
                return;
            }
        }
        if (i2 == 34) {
            if (iArr[1] != 0) {
                if (pt.f9203g[11] == 0) {
                    a3(23);
                    return;
                }
                return;
            } else {
                if (pt.f9203g[11] == 1) {
                    a3(23);
                    return;
                }
                return;
            }
        }
        if (i2 == 38) {
            if (iArr[1] != 0) {
                if (pt.f9203g[12] == 0) {
                    a3(25);
                    return;
                }
                return;
            } else {
                if (pt.f9203g[12] == 1) {
                    a3(25);
                    return;
                }
                return;
            }
        }
        if (i2 == 39) {
            int i3 = iArr[1];
            if (i3 == -2) {
                a3(9);
                return;
            } else {
                if (i3 != -1) {
                    return;
                }
                a3(10);
                return;
            }
        }
        if (i2 == 41) {
            if (iArr[1] != 0) {
                a3(3);
                return;
            } else {
                a3(2);
                return;
            }
        }
        if (i2 != 42) {
            return;
        }
        if (iArr[1] != 0) {
            a3(5);
        } else {
            a3(4);
        }
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(this.f5467d, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8832i = 1;
        otVar.f8830g = 0;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        otVar.f8838o = 0;
        otVar.f8831h = 0;
        otVar.f8839p = 0;
        st.A(this.f5465b);
        this.f8513a.f8836m = new int[]{33, 34, 35, 36, 37, 38, 39, 39, 41, 42, 55, 56, 67};
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        byte b2 = bArr[i2];
        if (b2 == 36) {
            byte b3 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(2, (b3 >> 6) & 1);
                st.z0(1, (b3 >> 7) & 1);
            } else {
                st.z0(2, (b3 >> 7) & 1);
                st.z0(1, (b3 >> 6) & 1);
            }
            st.z0(4, (b3 >> 5) & 1);
            st.z0(3, (b3 >> 4) & 1);
            st.z0(5, (b3 >> 3) & 1);
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 != 40) {
            if (b2 != 41) {
                return;
            }
            st.i(bArr[i2 + 3] & 255, bArr[i2 + 2] & 255, false, 6656);
            return;
        }
        int i4 = i2 + 2;
        st.z0(10, (bArr[i4] >> 7) & 1);
        st.z0(11, (bArr[i4] >> 6) & 1);
        st.z0(12, (bArr[i4] >> 5) & 1);
        st.z0(15, (bArr[i4] >> 1) & 1);
        int i5 = i2 + 3;
        st.z0(18, (bArr[i5] >> 7) & 1);
        st.z0(19, (bArr[i5] >> 6) & 1);
        st.z0(20, (bArr[i5] >> 5) & 1);
        st.z0(77, (bArr[i5] >> 5) & 7);
        st.z0(21, 15 & bArr[i5]);
        int i6 = i2 + 4;
        int i7 = bArr[i6] & 255;
        int i8 = i2 + 5;
        int i9 = bArr[i8] & 255;
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            i7 = bArr[i8] & 255;
            i9 = bArr[i6] & 255;
        }
        if (i7 == 0) {
            st.z0(27, -2);
        } else if (i7 == 31) {
            st.z0(27, -3);
        } else {
            st.z0(27, (i7 * 5) + 175);
        }
        if (i9 == 0) {
            st.z0(28, -2);
        } else if (i9 == 31) {
            st.z0(28, -3);
        } else {
            st.z0(28, (i9 * 5) + 175);
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f5467d);
        l0.b0.p0(this.f5468e);
        st.r0(this.f5465b);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 98) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0 && iArr != null && iArr.length > 0) {
            z.k.s(227, -32, 2, iArr[0], iArr[1]);
        }
    }

    public final void a3(int i2) {
        z.k.s(227, -32, 2, i2, 1);
        a.i.a0(100L);
        z.k.s(227, -32, 2, i2, 0);
    }
}
