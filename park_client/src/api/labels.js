// Українські назви значень перелічень (enum) серверної частини.
export const ACTIONS = {
  PLANTING: 'Висадка',
  TREATMENT: 'Лікування',
  ARTISTIC_TRIMMING: 'Художня обробка',
  DESTRUCTION: 'Знищення'
}

export const STATUSES = {
  ASSIGNED: { text: 'Видана', css: 'bg-warning text-dark' },
  REPORTED: { text: 'Відзвітовано', css: 'bg-info text-dark' },
  CONFIRMED: { text: 'Підтверджено', css: 'bg-success' }
}

export const KINDS = {
  TREE: 'Дерево',
  SHRUB: 'Кущ',
  FLOWER: 'Квітка',
  LAWN: 'Газон'
}

export const CONDITIONS = {
  HEALTHY: { text: 'Здорова', css: 'bg-success' },
  SICK: { text: 'Хвора', css: 'bg-danger' },
  DRY: { text: 'Всихає', css: 'bg-warning text-dark' },
  PLANNED: { text: 'Запланована', css: 'bg-secondary' },
  REMOVED: { text: 'Видалена', css: 'bg-dark' }
}
