package pl.bdygasinski.ecommerceplatform.testcore;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import java.lang.reflect.Method;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

@UnitTests
class EcommercePlatformDisplayNameGeneratorTest {

      private final EcommercePlatformDisplayNameGenerator generator = new EcommercePlatformDisplayNameGenerator();

      @ParameterizedTest( name = "[{index}] {0} -> {1}" )
      @ArgumentsSource( SampleUnitClassesProvider.class )
      void should_generate_unit_tests_display_name_and_strip_known_suffixes( Class<?> testClass,
                                                                             String expectedDisplayName )
      {
            String displayName = generator.generateDisplayNameForClass( testClass );

            assertThat( displayName ).isEqualTo( expectedDisplayName );
      }

      @ParameterizedTest( name = "[{index}] {0} -> {1}" )
      @ArgumentsSource( SampleIntegrationClassesProvider.class )
      void should_generate_integration_tests_display_name_and_strip_known_suffixes( Class<?> testClass,
                                                                                    String expectedDisplayName )
      {
            String displayName = generator.generateDisplayNameForClass( testClass );

            assertThat( displayName ).isEqualTo( expectedDisplayName );
      }

      @Test
      void should_generate_unknown_tests_display_name_when_neither_unit_nor_integration_annotation_is_present() {
            String displayName = generator.generateDisplayNameForClass( UnannotatedSampleTest.class );

            assertThat( displayName ).isEqualTo( "UnannotatedSample Unknown Tests" );
      }

      @Test
      void should_throw_exception_when_both_unit_and_integration_annotations_are_present() {
            assertThatThrownBy( () -> generator.generateDisplayNameForClass( BothAnnotationsSampleTest.class ) )
                  .isInstanceOf( IllegalStateException.class ).hasMessageContaining(
                                                                                     BothAnnotationsSampleTest.class
                                                                                           .getName() )
                  .hasMessageContaining( "@UnitTests" ).hasMessageContaining( "@IntegrationTests" );
      }

      @Test
      void should_keep_simple_name_when_stripping_suffix_would_leave_blank_name() {
            String displayName = generator.generateDisplayNameForClass( Test.class );

            assertThat( displayName ).isEqualTo( "Test Unknown Tests" );
      }

      @ParameterizedTest( name = "[{index}] {0} -> {1}" )
      @ArgumentsSource( NestedClassFixturesProvider.class )
      void should_generate_display_name_for_nested_class( Class<?> nestedClass, String expectedDisplayName ) {
            String displayName = generator.generateDisplayNameForNestedClass(
                                                                              List.of( EcommercePlatformDisplayNameGeneratorTest.class ),
                                                                              nestedClass );

            assertThat( displayName ).isEqualTo( expectedDisplayName );
      }

      @Test
      void should_replace_underscores_and_capitalize_first_letter_for_method()
            throws NoSuchMethodException
      {
            Method method = SampleMethodsFixture.class.getDeclaredMethod( "should_run_mockito_as_java_agent" );

            String displayName = generator.generateDisplayNameForMethod(
                                                                         List.of(),
                                                                         SampleMethodsFixture.class,
                                                                         method );

            assertThat( displayName ).isEqualTo( "Should run mockito as java agent" );
      }

      @Test
      void should_normalize_multiple_spaces_and_underscores_in_method_name()
            throws NoSuchMethodException
      {


            Method method = SampleMethodsFixture.class.getDeclaredMethod( "should___handle___multiple_underscores" );

            String displayName = generator.generateDisplayNameForMethod( List.of(),
                                                                         SampleMethodsFixture.class,
                                                                         method );

            assertThat( displayName ).isEqualTo( "Should handle multiple underscores" );
      }

      static class SampleUnitClassesProvider
            extends
                  AbstractNamedClassesProvider
      {
            SampleUnitClassesProvider() {
                  super( "SampleUnit Unit Tests", SampleUnitTest.class, SampleUnitTests.class, SampleUnitIT.class,
                         SampleUnitUT.class, SampleUnit.class );
            }
      }

      static class SampleIntegrationClassesProvider
            extends
                  AbstractNamedClassesProvider
      {
            SampleIntegrationClassesProvider() {
                  super( "SampleIntegration Integration Tests", SampleIntegrationTest.class,
                         SampleIntegrationTests.class, SampleIntegrationIT.class, SampleIntegrationUT.class,
                         SampleIntegration.class );
            }
      }

      static class NestedClassFixturesProvider
            extends
                  AbstractNamedClassesProvider
      {
            NestedClassFixturesProvider() {
                  super( "When order is empty", when_order_is_empty_Test.class, when_order_is_empty_Tests.class,
                         when_order_is_empty_IT.class, when_order_is_empty_UT.class );
            }
      }

      @UnitTests
      static class SampleUnitTest {}

      @UnitTests
      static class SampleUnitTests {}

      @UnitTests
      static class SampleUnitIT {}

      @UnitTests
      static class SampleUnitUT {}

      @UnitTests
      static class SampleUnit {}

      @IntegrationTests
      static class SampleIntegrationTest {}

      @IntegrationTests
      static class SampleIntegrationTests {}

      @IntegrationTests
      static class SampleIntegrationIT {}

      @IntegrationTests
      static class SampleIntegrationUT {}

      @IntegrationTests
      static class SampleIntegration {}

      static class UnannotatedSampleTest {}

      @UnitTests
      @IntegrationTests
      static class BothAnnotationsSampleTest {}

      static class when_order_is_empty_Test {}

      static class when_order_is_empty_Tests {}

      static class when_order_is_empty_IT {}

      static class when_order_is_empty_UT {}

      static class SampleMethodsFixture {
            void should_run_mockito_as_java_agent() {}

            void should___handle___multiple_underscores() {}
      }
}
