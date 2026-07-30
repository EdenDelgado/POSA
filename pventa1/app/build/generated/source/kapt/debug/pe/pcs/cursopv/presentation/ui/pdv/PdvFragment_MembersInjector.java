package pe.pcs.cursopv.presentation.ui.pdv;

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
public final class PdvFragment_MembersInjector implements MembersInjector<PdvFragment> {
  private final Provider<UtilsAdmob> utilsAdmobProvider;

  public PdvFragment_MembersInjector(Provider<UtilsAdmob> utilsAdmobProvider) {
    this.utilsAdmobProvider = utilsAdmobProvider;
  }

  public static MembersInjector<PdvFragment> create(Provider<UtilsAdmob> utilsAdmobProvider) {
    return new PdvFragment_MembersInjector(utilsAdmobProvider);
  }

  public static MembersInjector<PdvFragment> create(
      javax.inject.Provider<UtilsAdmob> utilsAdmobProvider) {
    return new PdvFragment_MembersInjector(Providers.asDaggerProvider(utilsAdmobProvider));
  }

  @Override
  public void injectMembers(PdvFragment instance) {
    injectUtilsAdmob(instance, utilsAdmobProvider.get());
  }

  @InjectedFieldSignature("pe.pcs.cursopv.presentation.ui.pdv.PdvFragment.utilsAdmob")
  public static void injectUtilsAdmob(PdvFragment instance, UtilsAdmob utilsAdmob) {
    instance.utilsAdmob = utilsAdmob;
  }
}
