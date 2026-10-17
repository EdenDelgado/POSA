package pe.pcs.cursopv.presentation.ui.main;

import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.presentation.common.UtilsAdmob;

@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class MainActivity_MembersInjector implements MembersInjector<MainActivity> {
  private final Provider<UtilsAdmob> utilsAdmobProvider;

  public MainActivity_MembersInjector(Provider<UtilsAdmob> utilsAdmobProvider) {
    this.utilsAdmobProvider = utilsAdmobProvider;
  }

  public static MembersInjector<MainActivity> create(Provider<UtilsAdmob> utilsAdmobProvider) {
    return new MainActivity_MembersInjector(utilsAdmobProvider);
  }

  public static MembersInjector<MainActivity> create(
      javax.inject.Provider<UtilsAdmob> utilsAdmobProvider) {
    return new MainActivity_MembersInjector(Providers.asDaggerProvider(utilsAdmobProvider));
  }

  @Override
  public void injectMembers(MainActivity instance) {
    injectUtilsAdmob(instance, utilsAdmobProvider.get());
  }

  @InjectedFieldSignature("pe.pcs.cursopv.presentation.ui.main.MainActivity.utilsAdmob")
  public static void injectUtilsAdmob(MainActivity instance, UtilsAdmob utilsAdmob) {
    instance.utilsAdmob = utilsAdmob;
  }
}
