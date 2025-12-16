const POST_STATUS_LABELS = {
  SEARCHING: "寻找中",
  CONTACTED: "已联系",
  RETURNED: "已归还"
}

function buildStatusOptions() {
  return [
    { label: "全部", value: "ALL" },
    { label: POST_STATUS_LABELS.SEARCHING, value: "SEARCHING" },
    { label: POST_STATUS_LABELS.CONTACTED, value: "CONTACTED" },
    { label: POST_STATUS_LABELS.RETURNED, value: "RETURNED" }
  ]
}

function getNextStatusOptions(currentStatus) {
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

module.exports = {
  POST_STATUS_LABELS,
  buildStatusOptions,
  getNextStatusOptions
}

