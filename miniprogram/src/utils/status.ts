export type PostStatusFilterOption = { label: string; value: string }
export type PostStatusOption = { label: string; value: string }

export const POST_STATUS_LABELS: Record<string, string> = {
  SEARCHING: "寻找中",
  CONTACTED: "已联系",
  RETURNED: "已归还"
}

export function buildStatusOptions(): PostStatusFilterOption[] {
  return [
    { label: "全部", value: "ALL" },
    { label: POST_STATUS_LABELS.SEARCHING, value: "SEARCHING" },
    { label: POST_STATUS_LABELS.CONTACTED, value: "CONTACTED" },
    { label: POST_STATUS_LABELS.RETURNED, value: "RETURNED" }
  ]
}

export function getNextStatusOptions(currentStatus: string): PostStatusOption[] {
  if (currentStatus === "SEARCHING") {
    return [
      { label: POST_STATUS_LABELS.CONTACTED, value: "CONTACTED" },
      { label: POST_STATUS_LABELS.RETURNED, value: "RETURNED" }
    ]
  }
  if (currentStatus === "CONTACTED") {
    return [{ label: POST_STATUS_LABELS.RETURNED, value: "RETURNED" }]
  }
  return []
}

