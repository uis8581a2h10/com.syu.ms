package k0;

import android.drm.DrmManagerClient;
import android.os.SystemProperties;
import android.text.format.Time;

/* JADX INFO: loaded from: classes2.dex */
public class an extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Runnable f3406b = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 118, 7, time.year + DrmManagerClient.ERROR_UNKNOWN, time.month + 1, time.monthDay, time.hour, time.minute, time.second, time.weekDay);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8832i = 1;
        otVar.f8830g = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        st.A(this.f3406b);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        byte b2 = bArr[i2];
        if (b2 == 36) {
            byte b3 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b3 >> 7) & 1);
                st.z0(2, (b3 >> 6) & 1);
            } else {
                st.z0(1, (b3 >> 6) & 1);
                st.z0(2, (b3 >> 7) & 1);
            }
            st.z0(3, (b3 >> 4) & 1);
            st.z0(4, (b3 >> 5) & 1);
            st.z0(5, (b3 >> 3) & 1);
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 125) {
            if ((bArr[i2 + 2] & 255) != 1) {
                return;
            }
            int i4 = i2 + 3;
            l0.c0.a((bArr[i4] >> 3) & 1, (bArr[i4] >> 4) & 1, 0);
            o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i4] & 255}, null, null);
            return;
        }
        switch (b2) {
            case 39:
                int i5 = i2 + 2;
                st.z0(99, (bArr[i5] >> 7) & 1);
                st.z0(100, (bArr[i5] >> 0) & 127);
                st.z0(101, bArr[i2 + 3] & 255);
                st.z0(102, bArr[i2 + 4] & 255);
                st.z0(103, bArr[i2 + 5] & 255);
                break;
            case 40:
                int i6 = i2 + 2;
                st.z0(10, (bArr[i6] >> 7) & 1);
                st.z0(11, (bArr[i6] >> 6) & 1);
                st.z0(12, (bArr[i6] >> 5) & 1);
                st.z0(68, (bArr[i6] >> 2) & 1);
                st.z0(65, (bArr[i6] >> 1) & 1);
                int i7 = i2 + 3;
                st.z0(18, (bArr[i7] >> 7) & 1);
                st.z0(19, (bArr[i7] >> 6) & 1);
                st.z0(20, (bArr[i7] >> 5) & 1);
                st.z0(21, (bArr[i7] >> 0) & 15);
                int i8 = i2 + 4;
                int i9 = bArr[i8] & 255;
                if (i9 == 0) {
                    st.z0(27, -2);
                } else if (i9 != 31) {
                    st.z0(27, bArr[i8] & 255);
                } else {
                    st.z0(27, -3);
                }
                st.z0(98, bArr[i2 + 6] & 255);
                break;
            case 41:
                st.i(bArr[i2 + 2], bArr[i2 + 3], false, 7800);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
        st.r0(this.f3406b);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 104) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, -32, 2, iArr[0], iArr[1]);
        } else {
            if (i2 != 1) {
                return;
            }
            z.k.s(227, 117, 2, iArr[0], iArr[1]);
        }
    }
}
