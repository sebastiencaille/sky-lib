package ch.scaille.tcwriter.server.mappers;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.mapstruct.Mapper;
import org.openapitools.jackson.nullable.JsonNullable;

@Mapper(componentModel = "jakarta")
public interface DefaultMappers {

    @Nullable
    default <T> T fromOptional(Optional<T> value) {
        return value.orElse(null);
    }

    default <T> Optional<T> toOptional(@Nullable T value) {
        return Optional.ofNullable(value);
    }

    @Nullable
    default JsonNullable<String> fromOptionalToJSsnNullable(Optional<String> value) {
        return value.map(JsonNullable::of).orElse(JsonNullable.undefined());
    }

    default Optional<String> fromJsonNullableToOptional(JsonNullable<String> value) {
        return value.map(Optional::ofNullable).orElse(Optional.empty());
    }


    default <T> List<T> setToList(Set<T> set)  {
    	return new ArrayList<>(set);
    }

    default <T> Set<T> listToSet(List<T> set)  {
    	return new HashSet<>(set);
    }

}
