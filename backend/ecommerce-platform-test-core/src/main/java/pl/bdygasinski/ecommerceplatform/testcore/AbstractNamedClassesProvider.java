package pl.bdygasinski.ecommerceplatform.testcore;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Named;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import org.junit.jupiter.params.support.ParameterDeclarations;

public abstract class AbstractNamedClassesProvider
      implements
            ArgumentsProvider
{
      private final String expected;
      private final List<Class<?>> classes;

      protected AbstractNamedClassesProvider( String expected, Class<?> ... classes ) {
            this.expected = expected;
            this.classes = List.of( classes );
      }

      @Override
      public Stream<? extends Arguments> provideArguments( ParameterDeclarations parameters,
                                                           ExtensionContext context )
      {
            return classes.stream().map( clazz -> Arguments.of( Named.of( clazz.getSimpleName(), clazz ), expected ) );
      }
}
