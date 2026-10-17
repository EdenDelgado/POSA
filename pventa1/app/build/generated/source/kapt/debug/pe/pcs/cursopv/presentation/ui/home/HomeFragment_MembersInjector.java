package pe.pcs.cursopv.presentation.ui.home;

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
public final class HomeFragment_MembersInjector implements MembersInjector<HomeFragment> {
  private final Provider<UtilsAdmob> utilsAdmobProvider;

  public HomeFragment_MembersInjector(Provider<UtilsAdmob> utilsAdmobProvider) {
    this.utilsAdmobProvider = utilsAdmobProvider;
  }

  public static MembersInjector<HomeFragment> create(Provider<UtilsAdmob> utilsAdmobProvider) {
    return new HomeFragment_MembersInjector(utilsAdmobProvider);
  }

  public static MembersInjector<HomeFragment> create(
      javax.inject.Provider<UtilsAdmob> utilsAdmobProvider) {
    return new HomeFragment_MembersInjector(Providers.asDaggerProvider(utilsAdmobProvider));
  }

  @Override
  public void injectMembers(HomeFragment instance) {
    injectUtilsAdmob(instance, utilsAdmobProvider.get());
  }

  @InjectedFieldSignature("pe.pcs.cursopv.presentation.ui.home.HomeFragment.utilsAdmob")
  public static void injectUtilsAdmob(HomeFragment instance, UtilsAdmob utilsAdmob) {
    instance.utilsAdmob = utilsAdmob;
  }
}
