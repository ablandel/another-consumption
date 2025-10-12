ALTER TABLE consumption SET (
  timescaledb.compress = true,
  timescaledb.compress_orderby = 'timestamp DESC',
  timescaledb.compress_segmentby = 'device_id'
);

SELECT add_compression_policy('consumption', INTERVAL '30 days')