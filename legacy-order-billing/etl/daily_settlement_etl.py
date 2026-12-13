#!/usr/bin/env python3
"""
Daily Settlement ETL Loader (Seeded with subtle bugs for Day 4 ETL Lab):
1. Does not deduplicate duplicate order_id rows in CSV.
2. Crashes on malformed/empty amount field instead of routing to dead-letter log.
3. Silent rounding drift due to float arithmetic instead of Decimal.
"""
import csv
import sys
from pathlib import Path


def load_settlements(csv_path: str) -> dict:
    total_gross = 0.0
    processed = []
    with open(csv_path, newline="", encoding="utf-8") as fh:
        reader = csv.DictReader(fh)
        for row in reader:
            order_id = row["order_id"].strip()
            amount = float(row["amount"])  # BUG: crashes on blank/invalid amount & uses float
            fee = round(amount * 0.025, 2)
            net = amount - fee
            total_gross += amount
            processed.append({
                "order_id": order_id,
                "gross": amount,
                "fee": fee,
                "net": net,
            })
    return {
        "count": len(processed),
        "total_gross": round(total_gross, 2),
        "rows": processed,
    }


if __name__ == "__main__":
    default_csv = Path(__file__).parent / "sample_settlements.csv"
    target = sys.argv[1] if len(sys.argv) > 1 else str(default_csv)
    result = load_settlements(target)
    print(f"Loaded {result['count']} settlements | Total Gross: ${result['total_gross']}")
