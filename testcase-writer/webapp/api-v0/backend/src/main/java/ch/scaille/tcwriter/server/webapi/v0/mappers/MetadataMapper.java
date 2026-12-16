package ch.scaille.tcwriter.server.webapi.v0.mappers;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;

import org.jspecify.annotations.Nullable;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

import ch.scaille.tcwriter.generated.api.model.v0.Metadata;
import ch.scaille.tcwriter.server.mappers.DefaultMappers;

@Mapper(unmappedTargetPolicy = ReportingPolicy.ERROR, uses = DefaultMappers.class)
public interface MetadataMapper {

	MetadataMapper MAPPER = Mappers.getMapper(MetadataMapper.class);

	Metadata convert(ch.scaille.tcwriter.model.Metadata model);
	
	ch.scaille.tcwriter.model.Metadata convert(Metadata model);

	@Nullable
	default LocalDateTime convert(@Nullable OffsetDateTime from) {
		if (from == null) {
			return null;
		}
		return from.toLocalDateTime();
	}

	@Nullable
	default OffsetDateTime convert(@Nullable LocalDateTime from) {
		if (from == null) {
			return null;
		}
		return from.atZone(ZoneId.systemDefault()).toOffsetDateTime();
	}

}
