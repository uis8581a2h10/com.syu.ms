package base;

import a.f;
import android.media.AudioManager;
import android.net.ProxyProperties;
import android.util.Log;
import m1.c;
import u0.i;

/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: base.a$a, reason: collision with other inner class name */
    public static class C0011a implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f335b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f336c = -1;

        public C0011a(int i2) {
            this.f334a = 3;
            this.f335b = -1;
            this.f334a = i2;
            int i3 = i();
            this.f335b = c.c(i2 + 1005, Math.max(0, Math.min(Configure.Property.AUDIO_STREAM_MAX_LIMIT.f(ProxyProperties.LOCAL_EXCL_LIST + this.f334a, i3), i3)));
        }

        @Override // base.a
        public void a(boolean z2) {
        }

        @Override // base.a
        public int b() {
            return this.f334a;
        }

        @Override // base.a
        public int c() {
            return f.f().getStreamVolume(this.f334a);
        }

        @Override // base.a
        public boolean d() {
            return ((Boolean) new j1.c("isStreamMute").g(f.f()).e(AudioManager.class).d(Integer.valueOf(this.f334a)).a()).booleanValue();
        }

        @Override // base.a
        public int e() {
            if (this.f335b < 0) {
                this.f335b = i();
            }
            return this.f335b;
        }

        @Override // base.a
        public int f(int i2) {
            if (this.f336c >= 0) {
                i2 = e();
            }
            Log.e("sound", " audioType = " + this.f334a + "  current: " + c() + " to :" + i2 + " max: " + e() + " sys max: " + i());
            f.b.f1877d.f1880c.i(this.f334a, i2);
            return 0;
        }

        @Override // base.a
        public void g(int i2) {
            if (i2 < 0) {
                return;
            }
            int iMin = Math.min(i2, i());
            boolean z2 = iMin != this.f335b;
            this.f335b = iMin;
            if (z2) {
                c.e(this.f334a + 1005, iMin);
                m1.a.f13561f.f16855a.edit().apply();
            }
            int iH = h();
            if (!f.b.f1877d.f1880c.h() || c() == iH) {
                f.f().setStreamVolume(this.f334a, e(), 0);
                return;
            }
            if (this.f336c >= 0) {
                iH = e();
            }
            f.f().setStreamVolume(this.f334a, iH, 0);
        }

        public int h() {
            boolean z2 = h0.c.G == 1 || h0.c.f2509m0 || (i.l3().r3() && u0.b.D == 15);
            boolean z3 = y0.f.T0 != 0;
            boolean z4 = y0.f.Q0 != 0;
            int i2 = ((this.f335b * y0.f.L) + 10) / 20;
            if (z2) {
                return c();
            }
            if (z3 && this.f334a != a.c.f43e.b()) {
                return c();
            }
            if (!z4 || this.f334a != a.c.f40b.b()) {
                return this.f335b;
            }
            if (y0.f.J == 1) {
                return i2;
            }
            return 0;
        }

        public int i() {
            return f.f().getStreamMaxVolume(this.f334a);
        }
    }

    void a(boolean z2);

    int b();

    int c();

    boolean d();

    int e();

    int f(int i2);

    void g(int i2);
}
