package k0;

import android.drm.DrmManagerClient;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.Spanned;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public class uo extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11143c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f11144d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 2}, new int[]{6, 18}, new int[]{7, 13}, new int[]{8, 26}, new int[]{9, 12}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f11145e = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 198, 6, (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN), (byte) (time.month + 1), (byte) time.monthDay, (byte) time.hour, (byte) time.minute, !DateFormat.is24HourFormat(App.c()) ? 1 : 0);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        st.A(this.f11145e);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8832i = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 32) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f11143c = b3 & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f11144d;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f11143c;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f11142b = i4;
                    break;
                }
                i4++;
            }
            int i6 = b4 & 255;
            if (i6 == 1) {
                if (i4 < iArr.length) {
                    l0.b0.l0(iArr[i4][1], 0);
                    return;
                }
                return;
            } else {
                if (i6 == 0) {
                    int i7 = this.f11142b;
                    if (i7 < iArr.length && i7 != 255) {
                        l0.b0.l0(iArr[i7][1], 1);
                    }
                    this.f11142b = 255;
                    return;
                }
                return;
            }
        }
        if (b2 == 36) {
            byte b5 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b5 >> 7) & 1);
                st.z0(2, (b5 >> 6) & 1);
            } else {
                st.z0(1, (b5 >> 6) & 1);
                st.z0(2, (b5 >> 7) & 1);
            }
            st.z0(3, (b5 >> 4) & 1);
            st.z0(4, (b5 >> 5) & 1);
            st.z0(5, (b5 >> 3) & 1);
            st.z0(0, (b5 >> 2) & 1);
            return;
        }
        if (b2 != 39) {
            if (b2 == 41) {
                st.i(bArr[i2 + 2] & 255, bArr[i2 + 3] & 255, false, 10752);
                return;
            }
            if (b2 == 48) {
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            }
            if (b2 != 56) {
                if (b2 != 53) {
                    if (b2 != 54) {
                        return;
                    }
                    st.y0(110, new String(bArr, i2 + 2, 17, Charset.forName("ascii")));
                    return;
                } else {
                    int i8 = i2 + 8;
                    u0.d.B3(SystemProperties.getInt("persist.fyt.temperature", 0) == 1 ? (((bArr[i8] * 9) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR) | 268435456) & (-1) : ((bArr[i8] & 255) * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
                    st.z0(109, (bArr[i2 + 11] & 255) | ((bArr[i2 + 9] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 10] << 8) & 65280));
                    return;
                }
            }
            int i9 = i2 + 2;
            st.z0(98, (bArr[i9] >> 7) & 1);
            st.z0(99, (bArr[i9] >> 6) & 1);
            st.z0(100, (bArr[i9] >> 5) & 1);
            st.z0(101, (bArr[i9] >> 4) & 1);
            st.z0(102, (bArr[i9] >> 3) & 1);
            st.z0(103, (bArr[i9] >> 2) & 1);
            st.z0(104, (bArr[i9] >> 1) & 1);
            st.z0(105, (bArr[i9] >> 0) & 1);
            int i10 = i2 + 3;
            st.z0(106, (bArr[i10] >> 7) & 1);
            st.z0(107, (bArr[i10] >> 5) & 3);
            st.z0(108, (bArr[i10] >> 3) & 3);
            return;
        }
        int i11 = i2 + 2;
        st.z0(10, (bArr[i11] >> 7) & 1);
        st.z0(11, (bArr[i11] >> 6) & 1);
        st.z0(12, (bArr[i11] >> 5) & 1);
        st.z0(13, (bArr[i11] >> 4) & 1);
        st.z0(65, (bArr[i11] >> 1) & 1);
        st.z0(16, (bArr[i11] >> 0) & 1);
        int i12 = i2 + 3;
        st.z0(18, (bArr[i12] >> 7) & 1);
        st.z0(19, (bArr[i12] >> 6) & 1);
        st.z0(20, (bArr[i12] >> 5) & 1);
        st.z0(21, (bArr[i12] >> 0) & 31);
        st.z0(49, (bArr[i2 + 6] >> 3) & 1);
        int i13 = i2 + 4;
        int i14 = bArr[i13] & 255;
        int i15 = i2 + 5;
        int i16 = bArr[i15] & 255;
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            i14 = bArr[i15] & 255;
            i16 = bArr[i13] & 255;
        }
        if (i14 == 0) {
            st.z0(27, -2);
        } else if (i14 == 255) {
            st.z0(27, -3);
        } else if (i14 < 30 || i14 > 64) {
            st.z0(27, -1);
        } else {
            st.z0(27, i14);
        }
        if (i16 == 0) {
            st.z0(28, -2);
            return;
        }
        if (i16 == 255) {
            st.z0(28, -3);
        } else if (i16 < 30 || i16 > 64) {
            st.z0(28, -1);
        } else {
            st.z0(28, i16);
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
        st.r0(this.f11145e);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 111) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 198, 2, iArr[0], iArr[1]);
        } else {
            if (i2 != 1) {
                return;
            }
            z.k.s(227, 144, 2, iArr[0], iArr[1]);
        }
    }
}
