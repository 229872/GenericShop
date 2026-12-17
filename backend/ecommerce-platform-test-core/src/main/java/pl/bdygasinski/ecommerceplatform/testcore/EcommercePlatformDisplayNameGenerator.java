package pl.bdygasinski.ecommerceplatform.testcore;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.platform.commons.support.AnnotationSupport;

class EcommercePlatformDisplayNameGenerator
      implements
            DisplayNameGenerator
{

      private static final String UNIT_TESTS_SUFFIX = "Unit Tests";
      private static final String INTEGRATION_TESTS_SUFFIX = "Integration Tests";

      private static final Pattern CLASS_SUFFIXES = Pattern.compile( "(Tests|Test|IT|UT)$" );
      private static final Pattern MULTIPLE_SPACES = Pattern.compile( "\\s+" );

      @Override
      public String generateDisplayNameForClass( Class<?> testClass ) {
            String baseName = stripClassSuffix( testClass.getSimpleName() );

            boolean isUnit = AnnotationSupport.isAnnotated( testClass, UnitTests.class );
            boolean isIntegration = AnnotationSupport.isAnnotated( testClass, IntegrationTests.class );

            if ( isUnit && isIntegration ) {
                  String exceptionMsg = String.format( "Class '%s' cannot be annotated with both @%s and @%s.",
                                                       testClass.getName(),
                                                       UnitTests.class.getSimpleName(),
                                                       IntegrationTests.class.getSimpleName() );
                  throw new IllegalStateException( exceptionMsg );
            }

            String correctSuffix = isUnit
                  ? UNIT_TESTS_SUFFIX
                  : isIntegration ? INTEGRATION_TESTS_SUFFIX : "Unknown Tests";
            return String.format( "%s %s", baseName, correctSuffix );
      }

      @Override
      public String generateDisplayNameForNestedClass( List<Class<?>> enclosingInstanceTypes, Class<?> nestedClass ) {
            String baseName = stripClassSuffix( nestedClass.getSimpleName() );
            return capitalizeFirst( baseName.replace( '_', ' ' ).trim() );
      }

      @Override
      public String generateDisplayNameForMethod( List<Class<?>> enclosingInstanceTypes, Class<?> testClass,
                                                  Method testMethod )
      {
            String raw = testMethod.getName().replace( '_', ' ' ).replace( "()", "" );
            String normalized = MULTIPLE_SPACES.matcher( raw.trim() ).replaceAll( " " );
            return capitalizeFirst( normalized );
      }

      private String stripClassSuffix( String simpleName ) {
            String withoutSuffix = CLASS_SUFFIXES.matcher( simpleName ).replaceAll( "" );
            return withoutSuffix.isBlank() ? simpleName : withoutSuffix;
      }

      private String capitalizeFirst( String text ) {
            if ( text.isEmpty() ) {
                  return text;
            }
            return text.substring( 0, 1 ).toUpperCase( Locale.ROOT ) + text.substring( 1 );
      }
}
