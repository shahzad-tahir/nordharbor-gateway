from datetime import date

from tabulate import tabulate

from .config import load_config


def nightly_summary(config_path):
    cfg = load_config(config_path)
    return f"{cfg.get('site', 'unknown site')} report for {date.today().isoformat()}"


def readings_table(rows):
    return tabulate(rows, headers=["sensor", "value"])
