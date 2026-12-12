import json


def load_package(filepath: str) -> dict:
    with open(filepath, "r", encoding="utf-8") as file:
        return json.load(file)


def search_translation_memory(translations: list, query: str) -> list:
    if not query or not query.strip():
        return []
    q = query.strip().lower()
    results = []
    for item in translations:
        if q in item.get("value", "").lower():
            results.append(item)
    return results


def calculate_project_progress(terms: list, translations: list, target_lang: str) -> float:
    if not terms:
        return 0.0
    approved_term_ids = set()
    for tr in translations:
        if tr.get("lang") == target_lang and tr.get("status") == "APPROVED":
            approved_term_ids.add(tr.get("term_id"))
    return round((len(approved_term_ids) / len(terms)) * 100, 2)


def validate_localization_package(terms: list, translations: list, lqa_issues: list) -> dict:
    errors = []
    translated_map = {tr.get("term_id"): tr for tr in translations}

    for term in terms:
        tid = term.get("id")
        if tid not in translated_map or not translated_map[tid].get("value", "").strip():
            errors.append(f"Отсутствует перевод для ключа: {term.get('key')}")

    for issue in lqa_issues:
        if not issue.get("resolved", False):
            errors.append(
                f"Нерешённый дефект LQA (ID {issue.get('id')}): {issue.get('description')}"
            )

    return {
        "is_ready_for_release": len(errors) == 0,
        "errors_count": len(errors),
        "errors": errors,
    }


if __name__ == "__main__":
    data = load_package("sample_package.json")
    print("Прогресс (ru):", calculate_project_progress(data["terms"], data["translations"], "ru"), "%")
    print("Поиск в TM ('игра'):", search_translation_memory(data["translations"], "игра"))
    print("Валидация пакета:", validate_localization_package(
        data["terms"], data["translations"], data["lqa_issues"]
    ))
