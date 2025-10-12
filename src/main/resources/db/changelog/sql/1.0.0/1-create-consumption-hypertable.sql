SELECT create_hypertable(
    'consumption',
    'timestamp',
    chunk_time_interval => INTERVAL '30 days'
);
